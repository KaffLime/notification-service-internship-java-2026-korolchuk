package com.example.notificationservice.service;

import com.example.notificationservice.dto.CreationRecordDto;
import com.example.notificationservice.dto.ResponseDto;
import com.example.notificationservice.mapper.TravelRequestHistoryMapper;
import com.example.notificationservice.model.TravelRequestHistory;
import com.example.notificationservice.repository.TravelRequestHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class TravelRequestHistoryService {

    private static final String topic = "travel-status-changed";
    private final TravelRequestHistoryRepository historyRepository;
    private final TravelRequestHistoryMapper historyMapper;

    @Transactional(readOnly = true)
    public Page<ResponseDto> getHistoryByTravelRequestId(@PathVariable Long id, Pageable pageable) {
        Page<TravelRequestHistory> page = historyRepository.findByTravelRequestId(id, pageable);

        return page.map(historyMapper::toDto);
    }

    @Transactional
    public ResponseDto createTravelRequestHistoryRecord(@RequestBody CreationRecordDto dto) {
        TravelRequestHistory entity = historyMapper.toEntity(dto);

        return historyMapper.toDto(historyRepository.save(entity));
    }

    @KafkaListener(topics = topic, groupId = "${spring.kafka.consumer.group-id}")
    public void consumeRequest(CreationRecordDto creationRecordDto) {
        TravelRequestHistory entity = historyMapper.toEntity(creationRecordDto);

        historyRepository.save(entity);
    }
}
