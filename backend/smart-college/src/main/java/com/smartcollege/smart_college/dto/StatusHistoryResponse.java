package com.smartcollege.smart_college.dto;

import java.time.LocalDateTime;

/**
 * What the API sends to the frontend for one history entry.
 * It only contains safe fields (never a password).
 */
public record StatusHistoryResponse(
        Integer historyId,
        String oldStatus,
        String newStatus,
        Integer changedBy,
        String changedByName,
        String changedByRole,
        String remarks,
        LocalDateTime changedAt) {
}