
package com.smartcollege.smart_college.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.entity.SensorReading;
import com.smartcollege.smart_college.repository.SensorReadingRepository;

@RestController
@RequestMapping("/api/sensor-readings")
@CrossOrigin(origins = "*")
public class SensorReadingController {

    private final SensorReadingRepository sensorReadingRepository;

    public SensorReadingController(
            SensorReadingRepository sensorReadingRepository) {

        this.sensorReadingRepository = sensorReadingRepository;

        System.out.println("SensorReadingController initialized");
    }

    // GET: Retrieve all sensor readings (Latest first)
    @GetMapping
    public ResponseEntity<List<SensorReading>> getAllReadings() {

        return ResponseEntity.ok(
                sensorReadingRepository.findAll(
                        Sort.by(Sort.Direction.DESC, "recordedAt")
                )
        );
    }

    // GET: Retrieve readings for a particular device
    @GetMapping("/device/{deviceId}")
    public ResponseEntity<List<SensorReading>> getReadingsByDevice(
            @PathVariable Integer deviceId) {

        return ResponseEntity.ok(
                sensorReadingRepository
                        .findByDeviceIdOrderByRecordedAtDesc(deviceId)
        );
    }

    // POST: Receive sensor readings from ESP8266
    @PostMapping
    public ResponseEntity<SensorReading> addReading(
            @RequestBody SensorReading reading) {

        System.out.println("POST SENSOR READING METHOD CALLED");

        reading.setReadingId(null);
        reading.setRecordedAt(LocalDateTime.now());

        SensorReading savedReading =
                sensorReadingRepository.save(reading);

        System.out.println("Sensor reading saved successfully!");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedReading);
    }
}
