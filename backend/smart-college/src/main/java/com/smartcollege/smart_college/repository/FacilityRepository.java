package com.smartcollege.smart_college.repository;

import com.smartcollege.smart_college.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepository extends JpaRepository<Facility, Integer> {
}