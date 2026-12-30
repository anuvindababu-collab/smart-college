package com.smartcollege.smart_college.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcollege.smart_college.entity.SensorReading;

public interface SensorReadingRepository
        extends JpaRepository<SensorReading, Integer> {

    List<SensorReading> findByDeviceIdOrderByRecordedAtDesc(
            Integer deviceId
    );
}