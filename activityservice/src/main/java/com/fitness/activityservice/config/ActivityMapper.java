package com.fitness.activityservice.config;

import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.model.Activity;
import org.mapstruct.Mapper;



@Mapper(componentModel = "spring")
public interface ActivityMapper {

    Activity toEntity(ActivityRequest request);

    ActivityResponse toResponse(Activity activity);
}