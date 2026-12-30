package com.smartcollege.smart_college.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.entity.IotAlert;
import com.smartcollege.smart_college.repository.IotAlertRepository;

@RestController
@RequestMapping("/api/iot-alerts")
@CrossOrigin(origins = "*")
public class IotAlertController {

    private final IotAlertRepository iotAlertRepository;

    public IotAlertController(
            IotAlertRepository iotAlertRepository) {
        this.iotAlertRepository = iotAlertRepository;
    }

    @GetMapping
    public ResponseEntity<List<IotAlert>> getAllAlerts() {
        return ResponseEntity.ok(
                iotAlertRepository.findAll()
        );
    }

    @GetMapping("/device/{deviceId}")
    public ResponseEntity<List<IotAlert>> getAlertsByDevice(
            @PathVariable Integer deviceId) {

        return ResponseEntity.ok(
                iotAlertRepository
                        .findByDeviceIdOrderByCreatedAtDesc(deviceId)
        );
    }
}