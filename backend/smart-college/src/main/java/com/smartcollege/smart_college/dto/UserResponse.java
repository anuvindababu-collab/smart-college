package com.smartcollege.smart_college.dto;

/**
 * Safe version of User sent to the frontend.
 * Never includes the password.
 */
public record UserResponse(
        Integer userId,
        String name,
        String email,
        String role,
        String phone) {
}