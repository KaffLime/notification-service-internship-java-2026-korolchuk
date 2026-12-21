package com.example.notificationservice.service;

import com.example.notificationservice.dto.CreationRecordDto;
import com.example.notificationservice.dto.ResponseDto;
import com.example.notificationservice.mapper.TravelRequestHistoryMapper;
import com.example.notificationservice.model.TravelRequestHistory;
import com.example.notificationservice.repository.TravelRequestHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public void createTravelRequestHistoryRecord(String idempotencyKey, String payload) {
        CreationRecordDto dto = jsonMapper.readValue(payload, CreationRecordDto.class);
        saveRecord(UUID.fromString(idempotencyKey), dto);
    }

    public void saveRecord(UUID idempotencyKey, CreationRecordDto dto) {
        TravelRequestHistory entity = historyMapper.toEntity(dto);
        entity.setIdempotencyKey(idempotencyKey);

        try {
            historyRepository.insert(entity);
        } catch (DuplicateKeyException ex) {
            log.warn(ex.getMessage());
        }
    }
}
