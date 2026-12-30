package com.smartcollege.smart_college.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.smartcollege.smart_college.entity.User;
import com.smartcollege.smart_college.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<User> getStaffUsers() {
        return userRepository.findByRole(User.Role.STAFF);
    }
}