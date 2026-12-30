package com.smartcollege.smart_college.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcollege.smart_college.entity.IotDevice;

public interface IotDeviceRepository
        extends JpaRepository<IotDevice, Integer> {
}