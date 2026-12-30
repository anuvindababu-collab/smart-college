package com.smartcollege.smart_college.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.entity.MaintenanceSchedule;
import com.smartcollege.smart_college.service.MaintenanceScheduleService;

@RestController
@RequestMapping("/api/maintenance-schedules")
@CrossOrigin(origins = "*")
public class MaintenanceScheduleController {

    private final MaintenanceScheduleService scheduleService;

    public MaintenanceScheduleController(
            MaintenanceScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public ResponseEntity<List<MaintenanceSchedule>> getAllSchedules() {
        return ResponseEntity.ok(scheduleService.getAllSchedules());
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<MaintenanceSchedule>> getSchedulesByDate(
            @PathVariable String date) {

        LocalDate scheduledDate = LocalDate.parse(date);

        return ResponseEntity.ok(
                scheduleService.getSchedulesByDate(scheduledDate));
    }

    @GetMapping("/staff/{staffId}")
    public ResponseEntity<List<MaintenanceSchedule>> getSchedulesByStaff(
            @PathVariable Integer staffId) {

        return ResponseEntity.ok(
                scheduleService.getSchedulesByStaff(staffId));
    }

    @GetMapping("/facility/{facilityId}")
    public ResponseEntity<List<MaintenanceSchedule>> getSchedulesByFacility(
            @PathVariable Integer facilityId) {

        return ResponseEntity.ok(
                scheduleService.getSchedulesByFacility(facilityId));
    }

    // Create a new cleaning schedule
    @PostMapping
    public ResponseEntity<MaintenanceSchedule> createSchedule(
            @RequestBody MaintenanceSchedule schedule) {

        MaintenanceSchedule savedSchedule =
                scheduleService.createSchedule(schedule);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedSchedule);
    }
}