package com.smartcollege.smart_college.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcollege.smart_college.entity.IotAlert;

public interface IotAlertRepository
        extends JpaRepository<IotAlert, Integer> {

    List<IotAlert> findByDeviceIdOrderByCreatedAtDesc(
            Integer deviceId
    );

    Optional<IotAlert> findFirstByDeviceIdAndAlertTypeAndStatusOrderByCreatedAtDesc(
            Integer deviceId,
            String alertType,
            IotAlert.Status status
    );
}