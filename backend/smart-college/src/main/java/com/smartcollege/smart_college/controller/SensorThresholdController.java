package com.smartcollege.smart_college.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.entity.SensorThreshold;
import com.smartcollege.smart_college.service.SensorThresholdService;

@RestController
@RequestMapping("/api/sensor-thresholds")
@CrossOrigin(origins = "*")
public class SensorThresholdController {


private final SensorThresholdService sensorThresholdService;

public SensorThresholdController(
        SensorThresholdService sensorThresholdService) {

    this.sensorThresholdService = sensorThresholdService;
}

@GetMapping
public ResponseEntity<List<SensorThreshold>> getAllThresholds() {
    return ResponseEntity.ok(
            sensorThresholdService.getAllThresholds()
    );
}

@GetMapping("/device/{deviceId}")
public ResponseEntity<List<SensorThreshold>> getThresholdsByDevice(
        @PathVariable Integer deviceId) {

    return ResponseEntity.ok(
            sensorThresholdService.getThresholdsByDevice(deviceId)
    );
}


}
