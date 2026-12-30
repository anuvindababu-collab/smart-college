package com.smartcollege.smart_college.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcollege.smart_college.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {

    List<Complaint> findByAssignedStaffId(Integer staffId);

    List<Complaint> findByStudentUserId(Integer studentId);

}