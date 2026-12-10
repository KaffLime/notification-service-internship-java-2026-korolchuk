package com.example.notificationservice.dto;


import com.example.notificationservice.model.TransferChannel;
import com.example.notificationservice.model.TravelRequestStatus;

import java.time.LocalDateTime;

public record CreationRecordDto(
        Long travelRequestId,
        TravelRequestStatus oldStatus,
        TravelRequestStatus newStatus,
        LocalDateTime notificationSentAt,
        TransferChannel channel
) {
}
