package com.example.notificationservice.mapper;

import com.example.notificationservice.dto.CreationRecordDto;
import com.example.notificationservice.dto.ResponseDto;
import com.example.notificationservice.model.TravelRequestHistory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TravelRequestHistoryMapper {

    ResponseDto toDto(TravelRequestHistory department);

    TravelRequestHistory toEntity(CreationRecordDto dto);
}
