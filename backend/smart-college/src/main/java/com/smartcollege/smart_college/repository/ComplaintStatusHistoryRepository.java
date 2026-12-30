package com.smartcollege.smart_college.repository;

import com.smartcollege.smart_college.entity.ComplaintStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintStatusHistoryRepository
        extends JpaRepository<ComplaintStatusHistory, Integer> {

    List<ComplaintStatusHistory>
            findByComplaintIdOrderByChangedAtAscHistoryIdAsc(Integer complaintId);
}