package com.calories.backend.service;

import com.calories.backend.dto.ActivityDto;
import com.calories.backend.entity.ActivityEntity;
import com.calories.backend.repository.ActivityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;

    public ActivityService(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    @Transactional(readOnly = true)
    public List<ActivityDto> findByDate(LocalDate date) {
        return activityRepository.findByActivityDateOrderByCreatedAtAsc(date)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public List<ActivityDto> replaceByDate(LocalDate date, List<ActivityDto> activities) {
        activityRepository.deleteByActivityDate(date);

        List<ActivityEntity> entities = activities.stream()
                .map(activity -> toEntity(activity, date))
                .toList();

        activityRepository.saveAll(entities);

        return findByDate(date);
    }

    private ActivityEntity toEntity(ActivityDto dto, LocalDate date) {
        ActivityEntity entity = new ActivityEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName().trim());
        entity.setCategory(dto.getCategory());
        entity.setCalories(dto.getCalories());
        entity.setActivityDate(date);
        return entity;
    }

    private ActivityDto toDto(ActivityEntity entity) {
        ActivityDto dto = new ActivityDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCategory(entity.getCategory());
        dto.setCalories(entity.getCalories());
        dto.setDate(entity.getActivityDate().toString());
        return dto;
    }
}

