package com.example.notificationservice.dto;


import com.example.notificationservice.model.TravelRequestStatus;

public record ResponseDto(
        String id,
        Long travelRequestId,
        TravelRequestStatus oldStatus,
        TravelRequestStatus newStatus
) {
}
