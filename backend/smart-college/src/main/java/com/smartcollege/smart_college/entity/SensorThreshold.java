package com.smartcollege.smart_college.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sensor_thresholds")
public class SensorThreshold {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "threshold_id")
private Integer thresholdId;

@Column(name = "device_id", nullable = false)
private Integer deviceId;

@Column(name = "sensor_type", nullable = false)
private String sensorType;

@Column(name = "parameter_name", nullable = false)
private String parameterName;

@Column(name = "min_value")
private Double minValue;

@Column(name = "max_value")
private Double maxValue;

@Column(name = "unit")
private String unit;

@Column(name = "updated_by")
private Integer updatedBy;

@Column(name = "updated_at")
private LocalDateTime updatedAt;

public SensorThreshold() {
}

public Integer getThresholdId() {
    return thresholdId;
}

public void setThresholdId(Integer thresholdId) {
    this.thresholdId = thresholdId;
}

public Integer getDeviceId() {
    return deviceId;
}

public void setDeviceId(Integer deviceId) {
    this.deviceId = deviceId;
}

public String getSensorType() {
    return sensorType;
}

public void setSensorType(String sensorType) {
    this.sensorType = sensorType;
}

public String getParameterName() {
    return parameterName;
}

public void setParameterName(String parameterName) {
    this.parameterName = parameterName;
}

public Double getMinValue() {
    return minValue;
}

public void setMinValue(Double minValue) {
    this.minValue = minValue;
}

public Double getMaxValue() {
    return maxValue;
}

public void setMaxValue(Double maxValue) {
    this.maxValue = maxValue;
}

public String getUnit() {
    return unit;
}

public void setUnit(String unit) {
    this.unit = unit;
}

public Integer getUpdatedBy() {
    return updatedBy;
}

public void setUpdatedBy(Integer updatedBy) {
    this.updatedBy = updatedBy;
}

public LocalDateTime getUpdatedAt() {
    return updatedAt;
}

public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
}


}
