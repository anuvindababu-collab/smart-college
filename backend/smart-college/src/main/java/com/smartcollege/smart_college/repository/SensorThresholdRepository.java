package com.smartcollege.smart_college.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcollege.smart_college.entity.SensorThreshold;

public interface SensorThresholdRepository extends JpaRepository<SensorThreshold, Integer> {


List<SensorThreshold> findByDeviceId(Integer deviceId);


}
