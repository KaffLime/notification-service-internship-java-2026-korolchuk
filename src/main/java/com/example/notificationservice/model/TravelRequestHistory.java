package com.example.notificationservice.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.UUID;

@Document(collection = "travel_requests_history")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class TravelRequestHistory {

    @Id
    private String id;

    @Indexed
    @Field("travel_request_id")
    private Long travelRequestId;

    @Field("old_status")
    private TravelRequestStatus oldStatus;

    @Field("new_status")
    private TravelRequestStatus newStatus;

    @Field("notification_sent_at")
    private LocalDateTime notificationSentAt;

    @Field("channel")
    private TransferChannel channel;

    @Indexed(unique = true)
    @Field("idempotency_key")
    private UUID idempotencyKey;
}
