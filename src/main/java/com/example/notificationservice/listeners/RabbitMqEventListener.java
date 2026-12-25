package com.example.notificationservice.listeners;

import com.example.notificationservice.dto.CreationRecordDto;
import com.example.notificationservice.service.TravelRequestHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RabbitMqEventListener {

    private final JsonMapper jsonMapper;
    private final TravelRequestHistoryService historyService;

    @RabbitListener(queues = "${app.rabbitmq.queues.status-changed}")
    public void consumeRabbitMqRequest(@Header("event-id") String idempotencyKey, @Payload String payload) {
        CreationRecordDto dto = jsonMapper.readValue(payload, CreationRecordDto.class);
        historyService.saveRecord(UUID.fromString(idempotencyKey), dto);
    }
}
