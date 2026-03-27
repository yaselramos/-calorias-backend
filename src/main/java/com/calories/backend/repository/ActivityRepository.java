package com.calories.backend.repository;

import com.calories.backend.entity.ActivityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ActivityRepository extends JpaRepository<ActivityEntity, String> {
    List<ActivityEntity> findByActivityDateOrderByCreatedAtAsc(LocalDate activityDate);

    void deleteByActivityDate(LocalDate activityDate);
}

