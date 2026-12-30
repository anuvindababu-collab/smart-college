package com.smartcollege.smart_college.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.entity.ComplaintCategory;
import com.smartcollege.smart_college.repository.ComplaintCategoryRepository;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class ComplaintCategoryController {

    private final ComplaintCategoryRepository categoryRepository;

    public ComplaintCategoryController(ComplaintCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Returns every category, used to fill the dropdown in the complaint form
    @GetMapping
    public ResponseEntity<List<ComplaintCategory>> getAllCategories() {
        return ResponseEntity.ok(categoryRepository.findAll());
    }
}