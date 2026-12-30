package com.smartcollege.smart_college.dto;

import java.time.LocalDateTime;

/**
 * Safe version of Complaint sent to the frontend.
 * Uses UserResponse for the student, so no password is ever included.
 */
public record ComplaintResponse(
        Integer complaintId,
        UserResponse student,
        Integer facilityId,
        Integer categoryId,
        String title,
        String description,
        String severity,
        String priority,
        String status,
        Integer assignedStaffId,
        String photoPath,
        String staffRemarks,
        LocalDateTime createdAt) {
}

