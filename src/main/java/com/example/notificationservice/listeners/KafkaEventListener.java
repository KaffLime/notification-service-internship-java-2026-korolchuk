package com.example.notificationservice.listeners;

import com.example.notificationservice.dto.CreationRecordDto;
import com.example.notificationservice.service.TravelRequestHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class KafkaEventListener {

    private final JsonMapper jsonMapper;
    private final TravelRequestHistoryService historyService;

    @KafkaListener(topics = "${app.kafka.topics.status-changed}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeKafkaRequest(@Header("event-id") String idempotencyKey, @Payload String payload) {
        CreationRecordDto dto = jsonMapper.readValue(payload, CreationRecordDto.class);
        historyService.saveRecord(UUID.fromString(idempotencyKey), dto);
    }
}
