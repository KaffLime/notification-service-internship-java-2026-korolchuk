package com.example.notificationservice.repository;

import com.example.notificationservice.model.TravelRequestHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TravelRequestHistoryRepository extends MongoRepository<TravelRequestHistory, String> {

    Page<TravelRequestHistory> findByTravelRequestId(Long id, Pageable pageable);
}
