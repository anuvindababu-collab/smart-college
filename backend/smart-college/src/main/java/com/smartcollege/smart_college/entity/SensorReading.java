package com.smartcollege.smart_college.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sensor_readings")
public class SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reading_id")
    private Integer readingId;

    @Column(name = "device_id", nullable = false)
    private Integer deviceId;

    @Column(name = "water_level", precision = 6, scale = 2)
    private BigDecimal waterLevel;

    @Column(name = "tds_value", precision = 8, scale = 2)
    private BigDecimal tdsValue;

    @Column(name = "turbidity_value", precision = 8, scale = 2)
    private BigDecimal turbidityValue;

    @Column(name = "recorded_at")
    private LocalDateTime recordedAt;

    public Integer getReadingId() {
        return readingId;
    }

    public void setReadingId(Integer readingId) {
        this.readingId = readingId;
    }

    public Integer getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Integer deviceId) {
        this.deviceId = deviceId;
    }

    public BigDecimal getWaterLevel() {
        return waterLevel;
    }

    public void setWaterLevel(BigDecimal waterLevel) {
        this.waterLevel = waterLevel;
    }

    public BigDecimal getTdsValue() {
        return tdsValue;
    }

    public void setTdsValue(BigDecimal tdsValue) {
        this.tdsValue = tdsValue;
    }

    public BigDecimal getTurbidityValue() {
        return turbidityValue;
    }

    public void setTurbidityValue(BigDecimal turbidityValue) {
        this.turbidityValue = turbidityValue;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }
}