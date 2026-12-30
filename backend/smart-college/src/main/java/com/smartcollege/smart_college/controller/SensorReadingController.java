
package com.smartcollege.smart_college.controller;

import java.math.BigDecimal;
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

import com.smartcollege.smart_college.entity.IotAlert;
import com.smartcollege.smart_college.entity.SensorReading;
import com.smartcollege.smart_college.entity.SensorThreshold;
import com.smartcollege.smart_college.repository.IotAlertRepository;
import com.smartcollege.smart_college.repository.SensorReadingRepository;
import com.smartcollege.smart_college.repository.SensorThresholdRepository;

@RestController
@RequestMapping("/api/sensor-readings")
@CrossOrigin(origins = "*")
public class SensorReadingController {

    private final SensorReadingRepository sensorReadingRepository;
    private final IotAlertRepository iotAlertRepository;
    private final SensorThresholdRepository sensorThresholdRepository;

    public SensorReadingController(
            SensorReadingRepository sensorReadingRepository,
            IotAlertRepository iotAlertRepository,
            SensorThresholdRepository sensorThresholdRepository) {

        this.sensorReadingRepository = sensorReadingRepository;
        this.iotAlertRepository = iotAlertRepository;
        this.sensorThresholdRepository = sensorThresholdRepository;

        System.out.println("SensorReadingController initialized");
    }

    // GET ALL SENSOR READINGS
    @GetMapping
    public ResponseEntity<List<SensorReading>> getAllReadings() {

        return ResponseEntity.ok(
                sensorReadingRepository.findAll(
                        Sort.by(Sort.Direction.DESC, "recordedAt")
                )
        );
    }

    // GET READINGS BY DEVICE ID
    @GetMapping("/device/{deviceId}")
    public ResponseEntity<List<SensorReading>> getReadingsByDevice(
            @PathVariable Integer deviceId) {

        return ResponseEntity.ok(
                sensorReadingRepository
                        .findByDeviceIdOrderByRecordedAtDesc(deviceId)
        );
    }

    // RECEIVE SENSOR DATA
    @PostMapping
    public ResponseEntity<SensorReading> addReading(
            @RequestBody SensorReading reading) {

        System.out.println("POST SENSOR READING METHOD CALLED");

        reading.setReadingId(null);
        reading.setRecordedAt(LocalDateTime.now());

        SensorReading savedReading =
                sensorReadingRepository.save(reading);

        System.out.println("Sensor reading saved successfully!");
        System.out.println("TEST DEBUG MESSAGE 123");
        System.out.println("SAVED WATER LEVEL: " + savedReading.getWaterLevel());
        System.out.println("SAVED DEVICE ID: " + savedReading.getDeviceId());

        // AUTOMATIC WATER LEVEL ALERT CHECK
        checkWaterLevelAlert(savedReading);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedReading);
    }

    // AUTOMATIC WATER LEVEL ALERT GENERATION
    private void checkWaterLevelAlert(SensorReading reading) {

        System.out.println(
                "CHECK ALERT METHOD CALLED. WATER LEVEL = "
                        + reading.getWaterLevel()
        );

        if (reading.getWaterLevel() == null) {

            System.out.println("WATER LEVEL IS NULL. ALERT CHECK SKIPPED.");
            return;
        }

        Integer deviceId = reading.getDeviceId();

        System.out.println("CHECKING DEVICE ID: " + deviceId);

        // GET DEVICE THRESHOLDS
        List<SensorThreshold> thresholds =
                sensorThresholdRepository.findByDeviceId(deviceId);

        BigDecimal minimumLevel = thresholds.stream()
                .filter(t -> "WATER_LEVEL".equalsIgnoreCase(t.getSensorType()))
                .map(SensorThreshold::getMinValue)
                .filter(value -> value != null)
                .map(value -> BigDecimal.valueOf(value))
                .findFirst()
                .orElse(BigDecimal.valueOf(20));

        BigDecimal currentLevel = reading.getWaterLevel();

        System.out.println("DEBUG WATER LEVEL: " + currentLevel);
        System.out.println("DEBUG MINIMUM LEVEL: " + minimumLevel);

        // FIND EXISTING ACTIVE ALERT
        IotAlert activeAlert = iotAlertRepository
                .findFirstByDeviceIdAndAlertTypeAndStatusOrderByCreatedAtDesc(
                        deviceId,
                        "WATER_LEVEL",
                        IotAlert.Status.ACTIVE
                )
                .orElse(null);

        // LOW WATER LEVEL
        if (currentLevel.compareTo(minimumLevel) <= 0) {

            if (activeAlert == null) {

                IotAlert alert = new IotAlert();

                alert.setDeviceId(deviceId);
                alert.setAlertType("WATER_LEVEL");

                alert.setAlertMessage(
                        "Low water level detected! Current level: "
                                + currentLevel + "%"
                );

                alert.setSeverity(IotAlert.Severity.HIGH);
                alert.setReadingValue(currentLevel);
                alert.setThresholdValue(minimumLevel);
                alert.setStatus(IotAlert.Status.ACTIVE);
                alert.setCreatedAt(LocalDateTime.now());

                iotAlertRepository.save(alert);

                System.out.println("LOW WATER LEVEL ALERT CREATED!");

            } else {

                System.out.println("ACTIVE WATER LEVEL ALERT ALREADY EXISTS.");
            }

        } else {

            // WATER LEVEL NORMAL - RESOLVE ALERT
            if (activeAlert != null) {

                activeAlert.setStatus(IotAlert.Status.RESOLVED);
                activeAlert.setResolvedAt(LocalDateTime.now());

                iotAlertRepository.save(activeAlert);

                System.out.println("WATER LEVEL ALERT RESOLVED!");

            } else {

                System.out.println("WATER LEVEL NORMAL. NO ACTIVE ALERT.");
            }
        }
    }
}
