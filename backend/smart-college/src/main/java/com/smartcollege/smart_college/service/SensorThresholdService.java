package com.smartcollege.smart_college.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smartcollege.smart_college.entity.SensorThreshold;
import com.smartcollege.smart_college.repository.SensorThresholdRepository;

@Service
public class SensorThresholdService {


private final SensorThresholdRepository sensorThresholdRepository;

public SensorThresholdService(
        SensorThresholdRepository sensorThresholdRepository) {

    this.sensorThresholdRepository = sensorThresholdRepository;
}

public List<SensorThreshold> getAllThresholds() {
    return sensorThresholdRepository.findAll();
}

public List<SensorThreshold> getThresholdsByDevice(Integer deviceId) {
    return sensorThresholdRepository.findByDeviceId(deviceId);
}


}
