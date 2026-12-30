package com.smartcollege.smart_college.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.dto.ComplaintResponse;
import com.smartcollege.smart_college.dto.StatusHistoryResponse;
import com.smartcollege.smart_college.dto.UserResponse;
import com.smartcollege.smart_college.entity.Complaint;
import com.smartcollege.smart_college.service.ComplaintService;
import com.smartcollege.smart_college.service.UserService;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {

    private final ComplaintService complaintService;
    private final UserService userService;

    public ComplaintController(
            ComplaintService complaintService,
            UserService userService) {

        this.complaintService = complaintService;
        this.userService = userService;
    }

    private String readRemarks(Map<String, String> request) {
        return request == null ? null : request.get("remarks");
    }

    private Integer readChangedBy(Map<String, String> request) {

        if (request == null || request.get("changedBy") == null) {
            return null;
        }

        try {
            return Integer.valueOf(request.get("changedBy"));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @PostMapping
    public ResponseEntity<ComplaintResponse> createComplaint(
            @RequestBody Complaint complaint) {

        ComplaintResponse savedComplaint =
                complaintService.createComplaint(complaint);

        return ResponseEntity.ok(savedComplaint);
    }

    @GetMapping
    public ResponseEntity<List<ComplaintResponse>> getAllComplaints() {

        return ResponseEntity.ok(
                complaintService.getAllComplaints()
        );
    }

    @GetMapping("/staff/{staffId}")
    public ResponseEntity<List<ComplaintResponse>> getComplaintsByStaff(
            @PathVariable Integer staffId) {

        return ResponseEntity.ok(
                complaintService.getComplaintsByStaff(staffId)
        );
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ComplaintResponse>> getComplaintsByStudent(
            @PathVariable Integer studentId) {

        return ResponseEntity.ok(
                complaintService.getComplaintsByStudent(studentId)
        );
    }

    @GetMapping("/staff")
    public ResponseEntity<List<UserResponse>> getStaffUsers() {

        List<UserResponse> staff =
                userService.getStaffUsers()
                        .stream()
                        .map(complaintService::toUserResponse)
                        .toList();

        return ResponseEntity.ok(staff);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplaintResponse> getComplaintById(
            @PathVariable Integer id) {

        ComplaintResponse complaint =
                complaintService.getComplaintById(id);

        if (complaint == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(complaint);
    }

    @GetMapping("/{id}/history")
    public ResponseEntity<List<StatusHistoryResponse>> getHistory(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                complaintService.getHistory(id)
        );
    }

    @PutMapping("/{id}/assign/{staffId}")
    public ResponseEntity<?> assignStaff(
            @PathVariable Integer id,
            @PathVariable Integer staffId,
            @RequestBody(required = false)
            Map<String, String> request) {

        try {

            ComplaintResponse complaint =
                    complaintService.assignStaff(
                            id,
                            staffId,
                            readChangedBy(request)
                    );

            if (complaint == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(complaint);

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<?> updateStatus(
            @PathVariable Integer id,
            @PathVariable String status,
            @RequestBody(required = false)
            Map<String, String> request) {

        try {

            ComplaintResponse complaint =
                    complaintService.updateStatus(
                            id,
                            status,
                            readRemarks(request),
                            readChangedBy(request)
                    );

            if (complaint == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(complaint);

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @PutMapping("/{id}/verify")
    public ResponseEntity<?> verifyComplaint(
            @PathVariable Integer id,
            @RequestBody(required = false)
            Map<String, String> request) {

        try {

            ComplaintResponse complaint =
                    complaintService.verifyComplaint(
                            id,
                            readRemarks(request),
                            readChangedBy(request)
                    );

            if (complaint == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(complaint);

        } catch (IllegalStateException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @PutMapping("/{id}/close")
    public ResponseEntity<?> closeComplaint(
            @PathVariable Integer id,
            @RequestBody(required = false)
            Map<String, String> request) {

        try {

            ComplaintResponse complaint =
                    complaintService.closeComplaint(
                            id,
                            readRemarks(request),
                            readChangedBy(request)
                    );

            if (complaint == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(complaint);

        } catch (IllegalStateException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}