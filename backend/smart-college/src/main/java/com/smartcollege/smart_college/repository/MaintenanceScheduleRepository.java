package com.smartcollege.smart_college.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcollege.smart_college.entity.MaintenanceSchedule;

public interface MaintenanceScheduleRepository
        extends JpaRepository<MaintenanceSchedule, Integer> {

    List<MaintenanceSchedule> findByScheduledDate(LocalDate scheduledDate);

    List<MaintenanceSchedule> findByStatus(
            MaintenanceSchedule.Status status
    );

    List<MaintenanceSchedule> findByAssignedStaffId(
            Integer assignedStaffId
    );

    List<MaintenanceSchedule> findByFacilityId(
            Integer facilityId
    );
}