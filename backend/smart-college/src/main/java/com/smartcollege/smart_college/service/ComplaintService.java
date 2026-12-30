package com.smartcollege.smart_college.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartcollege.smart_college.dto.ComplaintResponse;
import com.smartcollege.smart_college.dto.StatusHistoryResponse;
import com.smartcollege.smart_college.dto.UserResponse;
import com.smartcollege.smart_college.entity.Complaint;
import com.smartcollege.smart_college.entity.ComplaintStatusHistory;
import com.smartcollege.smart_college.entity.User;
import com.smartcollege.smart_college.repository.ComplaintRepository;
import com.smartcollege.smart_college.repository.ComplaintStatusHistoryRepository;
import com.smartcollege.smart_college.repository.UserRepository;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;
    private final ComplaintStatusHistoryRepository historyRepository;

    public ComplaintService(
            ComplaintRepository complaintRepository,
            UserRepository userRepository,
            ComplaintStatusHistoryRepository historyRepository) {

        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
        this.historyRepository = historyRepository;
    }

    // ---------- DTO conversion helpers ----------

    // Turns a User entity into the safe UserResponse (no password)
    public UserResponse toUserResponse(User user) {

        if (user == null) {
            return null;
        }

        return new UserResponse(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getRole() != null ? user.getRole().name() : null,
                user.getPhone()
        );
    }

    // Turns a Complaint entity into the safe ComplaintResponse (no password)
    public ComplaintResponse toComplaintResponse(Complaint complaint) {

        if (complaint == null) {
            return null;
        }

        return new ComplaintResponse(
                complaint.getComplaintId(),
                toUserResponse(complaint.getStudent()),
                complaint.getFacilityId(),
                complaint.getCategoryId(),
                complaint.getTitle(),
                complaint.getDescription(),
                complaint.getSeverity() != null ? complaint.getSeverity().name() : null,
                complaint.getPriority() != null ? complaint.getPriority().name() : null,
                complaint.getStatus() != null ? complaint.getStatus().name() : null,
                complaint.getAssignedStaffId(),
                complaint.getPhotoPath(),
                complaint.getStaffRemarks(),
                complaint.getCreatedAt()
        );
    }

    // ---------- history helper ----------

    private void recordHistory(
            Integer complaintId,
            Complaint.Status oldStatus,
            Complaint.Status newStatus,
            Integer changedBy,
            String remarks) {

        ComplaintStatusHistory history = new ComplaintStatusHistory();
        history.setComplaintId(complaintId);
        history.setOldStatus(oldStatus);
        history.setNewStatus(newStatus);
        history.setChangedBy(changedBy);

        if (hasText(remarks)) {
            history.setRemarks(remarks.trim());
        }

        historyRepository.save(history);
    }

    private boolean hasText(String text) {
        return text != null && !text.trim().isEmpty();
    }

    // ---------- complaints (DTO-returning versions) ----------

    @Transactional
    public ComplaintResponse createComplaint(Complaint complaint) {

        Complaint saved = complaintRepository.save(complaint);

        Integer studentId =
                saved.getStudent() != null
                        ? saved.getStudent().getUserId()
                        : null;

        recordHistory(
                saved.getComplaintId(),
                null,
                saved.getStatus(),
                studentId,
                "Complaint submitted"
        );

        return toComplaintResponse(saved);
    }

    public List<ComplaintResponse> getAllComplaints() {
        return complaintRepository.findAll()
                .stream()
                .map(this::toComplaintResponse)
                .toList();
    }

    public List<ComplaintResponse> getComplaintsByStaff(Integer staffId) {
        return complaintRepository.findByAssignedStaffId(staffId)
                .stream()
                .map(this::toComplaintResponse)
                .toList();
    }

    public List<ComplaintResponse> getComplaintsByStudent(Integer studentId) {
        return complaintRepository.findByStudentUserId(studentId)
                .stream()
                .map(this::toComplaintResponse)
                .toList();
    }

    public ComplaintResponse getComplaintById(Integer id) {
        return complaintRepository
                .findById(id)
                .map(this::toComplaintResponse)
                .orElse(null);
    }

    public List<StatusHistoryResponse> getHistory(Integer complaintId) {

        return historyRepository
                .findByComplaintIdOrderByChangedAtAscHistoryIdAsc(complaintId)
                .stream()
                .map(h -> {

                    String name = null;
                    String role = null;

                    if (h.getChangedBy() != null) {
                        User user =
                                userRepository
                                        .findById(h.getChangedBy())
                                        .orElse(null);

                        if (user != null) {
                            name = user.getName();
                            role = user.getRole().name();
                        }
                    }

                    return new StatusHistoryResponse(
                            h.getHistoryId(),
                            h.getOldStatus() != null
                                    ? h.getOldStatus().name()
                                    : null,
                            h.getNewStatus().name(),
                            h.getChangedBy(),
                            name,
                            role,
                            h.getRemarks(),
                            h.getChangedAt()
                    );
                })
                .toList();
    }

    @Transactional
    public ComplaintResponse assignStaff(
            Integer complaintId,
            Integer staffId,
            Integer changedBy) {

        Complaint complaint =
                complaintRepository
                        .findById(complaintId)
                        .orElse(null);

        if (complaint == null) {
            return null;
        }

        User staff =
                userRepository
                        .findById(staffId)
                        .orElse(null);

        if (staff == null ||
                staff.getRole() != User.Role.STAFF) {

            throw new IllegalArgumentException(
                    "Selected user is not a staff member"
            );
        }

        Complaint.Status oldStatus = complaint.getStatus();

        complaint.setAssignedStaffId(staffId);

        complaint.setStatus(
                Complaint.Status.ASSIGNED
        );

        Complaint saved = complaintRepository.save(complaint);

        recordHistory(
                complaintId,
                oldStatus,
                Complaint.Status.ASSIGNED,
                changedBy,
                "Assigned to " + staff.getName()
        );

        return toComplaintResponse(saved);
    }

    @Transactional
    public ComplaintResponse updateStatus(
            Integer complaintId,
            String newStatus,
            String remarks,
            Integer changedBy) {

        Complaint complaint =
                complaintRepository
                        .findById(complaintId)
                        .orElse(null);

        if (complaint == null) {
            return null;
        }

        Complaint.Status status;

        try {
            status =
                    Complaint.Status.valueOf(
                            newStatus
                    );
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid complaint status"
            );
        }

        Complaint.Status oldStatus = complaint.getStatus();

        complaint.setStatus(status);

        if (hasText(remarks)) {
            complaint.setStaffRemarks(remarks);
        }

        Complaint saved = complaintRepository.save(complaint);

        recordHistory(
                complaintId,
                oldStatus,
                status,
                changedBy,
                remarks
        );

        return toComplaintResponse(saved);
    }

    @Transactional
    public ComplaintResponse verifyComplaint(
            Integer complaintId,
            String remarks,
            Integer changedBy) {

        Complaint complaint =
                complaintRepository
                        .findById(complaintId)
                        .orElse(null);

        if (complaint == null) {
            return null;
        }

        if (complaint.getStatus() !=
                Complaint.Status.COMPLETED) {

            throw new IllegalStateException(
                    "Only completed complaints can be verified"
            );
        }

        complaint.setStatus(
                Complaint.Status.VERIFICATION
        );

        if (hasText(remarks)) {
            complaint.setStaffRemarks(remarks);
        }

        Complaint saved = complaintRepository.save(complaint);

        recordHistory(
                complaintId,
                Complaint.Status.COMPLETED,
                Complaint.Status.VERIFICATION,
                changedBy,
                remarks
        );

        return toComplaintResponse(saved);
    }

    @Transactional
    public ComplaintResponse closeComplaint(
            Integer complaintId,
            String remarks,
            Integer changedBy) {

        Complaint complaint =
                complaintRepository
                        .findById(complaintId)
                        .orElse(null);

        if (complaint == null) {
            return null;
        }

        if (complaint.getStatus() !=
                Complaint.Status.VERIFICATION) {

            throw new IllegalStateException(
                    "Only verified complaints can be closed"
            );
        }

        complaint.setStatus(
                Complaint.Status.CLOSED
        );

        if (hasText(remarks)) {
            complaint.setStaffRemarks(remarks);
        }

        Complaint saved = complaintRepository.save(complaint);

        recordHistory(
                complaintId,
                Complaint.Status.VERIFICATION,
                Complaint.Status.CLOSED,
                changedBy,
                remarks
        );

        return toComplaintResponse(saved);
    }
}

