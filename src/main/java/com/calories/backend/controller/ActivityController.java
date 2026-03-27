package com.calories.backend.controller;

import com.calories.backend.dto.ActivityDto;
import com.calories.backend.dto.BulkSaveActivitiesRequest;
import com.calories.backend.service.ActivityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @GetMapping
    public ResponseEntity<List<ActivityDto>> getByDate(@RequestParam("date") String date) {
        LocalDate parsedDate = LocalDate.parse(date);
        return ResponseEntity.ok(activityService.findByDate(parsedDate));
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<ActivityDto>> saveByDate(@Valid @RequestBody BulkSaveActivitiesRequest request) {
        LocalDate parsedDate = LocalDate.parse(request.getDate());
        List<ActivityDto> saved = activityService.replaceByDate(parsedDate, request.getActivities());
        return ResponseEntity.ok(saved);
    }
}

