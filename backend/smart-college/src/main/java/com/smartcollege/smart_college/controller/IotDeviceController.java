package com.smartcollege.smart_college.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.entity.IotDevice;
import com.smartcollege.smart_college.repository.IotDeviceRepository;

@RestController
@RequestMapping("/api/iot-devices")
@CrossOrigin(origins = "*")
public class IotDeviceController {

    private final IotDeviceRepository iotDeviceRepository;

    public IotDeviceController(
            IotDeviceRepository iotDeviceRepository) {
        this.iotDeviceRepository = iotDeviceRepository;
    }

    @GetMapping
    public ResponseEntity<List<IotDevice>> getAllDevices() {
        return ResponseEntity.ok(
                iotDeviceRepository.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<IotDevice> getDeviceById(
            @PathVariable Integer id) {

        return iotDeviceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}