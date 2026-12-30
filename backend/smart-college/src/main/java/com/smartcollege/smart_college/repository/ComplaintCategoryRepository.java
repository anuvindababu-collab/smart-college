package com.smartcollege.smart_college.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcollege.smart_college.entity.ComplaintCategory;

public interface ComplaintCategoryRepository extends JpaRepository<ComplaintCategory, Integer> {
}