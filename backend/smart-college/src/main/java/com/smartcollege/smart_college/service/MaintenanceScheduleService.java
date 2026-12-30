package com.smartcollege.smart_college.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.smartcollege.smart_college.entity.MaintenanceSchedule;
import com.smartcollege.smart_college.repository.MaintenanceScheduleRepository;

@Service
public class MaintenanceScheduleService {

    private final MaintenanceScheduleRepository scheduleRepository;

    public MaintenanceScheduleService(
            MaintenanceScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    public List<MaintenanceSchedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public List<MaintenanceSchedule> getSchedulesByDate(
            LocalDate date) {
        return scheduleRepository.findByScheduledDate(date);
    }

    public List<MaintenanceSchedule> getSchedulesByStaff(
            Integer staffId) {
        return scheduleRepository.findByAssignedStaffId(staffId);
    }

    public List<MaintenanceSchedule> getSchedulesByFacility(
            Integer facilityId) {
        return scheduleRepository.findByFacilityId(facilityId);
    }

    // Create a new cleaning schedule
    public MaintenanceSchedule createSchedule(
            MaintenanceSchedule schedule) {

        schedule.setScheduleId(null);
        schedule.setStatus(MaintenanceSchedule.Status.SCHEDULED);

        return scheduleRepository.save(schedule);
    }
}