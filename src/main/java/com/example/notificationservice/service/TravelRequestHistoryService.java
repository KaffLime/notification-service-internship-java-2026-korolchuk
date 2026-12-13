package com.example.notificationservice.service;

import com.example.notificationservice.dto.CreationRecordDto;
import com.example.notificationservice.dto.ResponseDto;
import com.example.notificationservice.mapper.TravelRequestHistoryMapper;
import com.example.notificationservice.model.TravelRequestHistory;
import com.example.notificationservice.repository.TravelRequestHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TravelRequestHistoryService {

    private final TravelRequestHistoryRepository historyRepository;
    private final TravelRequestHistoryMapper historyMapper;
    private final JsonMapper jsonMapper;

    public Page<ResponseDto> getHistoryByTravelRequestId(Long id, Pageable pageable) {
        Page<TravelRequestHistory> page = historyRepository.findByTravelRequestId(id, pageable);

        return page.map(historyMapper::toDto);
    }

    public ResponseEntity<Void> createTravelRequestHistoryRecord(String idempotencyKey, String payload) {
        try {
            CreationRecordDto dto = jsonMapper.readValue(payload, CreationRecordDto.class);
            saveRecord(UUID.fromString(idempotencyKey), dto);
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().build();
        }

        return ResponseEntity.ok().build();
    }

    @KafkaListener(topics = "${app.kafka.topics.status-changed}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeKafkaRequest(@Header("event-id") String idempotencyKey, @Payload String payload) {
        CreationRecordDto dto = jsonMapper.readValue(payload, CreationRecordDto.class);
        saveRecord(UUID.fromString(idempotencyKey), dto);
    }

    @RabbitListener(queues = "${app.rabbitmq.queues.status-changed}")
    public void consumeRabbitMqRequest(@Header("event-id") String idempotencyKey, @Payload String payload) {
        CreationRecordDto dto = jsonMapper.readValue(payload, CreationRecordDto.class);
        saveRecord(UUID.fromString(idempotencyKey), dto);
    }

    private void saveRecord(UUID idempotencyKey, CreationRecordDto dto) {
        TravelRequestHistory entity = historyMapper.toEntity(dto);
        entity.setIdempotencyKey(idempotencyKey);

        try {
            historyRepository.save(entity);
        } catch (DuplicateKeyException ex) {
            log.warn(ex.getMessage());
        }
    }
}
