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

@Document(collection = "travel_requests_history")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class TravelRequestHistory {

    @Id
    @Field("id")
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
}
