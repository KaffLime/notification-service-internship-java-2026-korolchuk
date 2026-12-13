package com.example.notificationservice.controller;

import com.example.notificationservice.dto.ResponseDto;
import com.example.notificationservice.service.TravelRequestHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/history")
@RequiredArgsConstructor
public class TravelRequestHistoryController {

    private final TravelRequestHistoryService historyService;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Page<ResponseDto> getHistoryByTravelRequestId(@PathVariable Long id, Pageable pageable) {
        return historyService.getHistoryByTravelRequestId(id, pageable);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Void> createTravelRequestHistoryRecord(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @RequestBody String payload
    ) {
        return historyService.createTravelRequestHistoryRecord(idempotencyKey, payload);
    }
}
