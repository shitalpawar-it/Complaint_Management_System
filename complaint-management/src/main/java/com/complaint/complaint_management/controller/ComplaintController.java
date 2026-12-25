package com.complaint.complaint_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.complaint.complaint_management.service.ComplaintService;
import com.complaint.complaint_management.service.UserService;
import com.complaint.complaint_management.dto.ComplaintRequest;
import com.complaint.complaint_management.dto.ComplaintResponse;
import com.complaint.complaint_management.entity.User;
import com.complaint.complaint_management.repository.UserRepository;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "http://localhost:5173")
public class ComplaintController {

    private final ComplaintService complaintService;
    private final UserRepository userRepository;

    public ComplaintController(
            ComplaintService complaintService,
            UserRepository userRepository) {

        this.complaintService = complaintService;
        this.userRepository = userRepository;
    }

    @PostMapping("/add")
    public ComplaintResponse addComplaint(
            @RequestBody ComplaintRequest request) {

        return complaintService.submitComplaint(request);
    }

    @GetMapping("/user/{userId}")
    public List<ComplaintResponse> getMyComplaints(
            @PathVariable Long userId) {

        return complaintService.getMyComplaints(userId);
    }

    @GetMapping("/all")
    public List<ComplaintResponse> getAllComplaints(
            @RequestParam Long adminId) {

        checkAdmin(adminId);

        return complaintService.getAllComplaints();
    }

    @PutMapping("/{complaintId}/status")
    public ComplaintResponse updateStatus(
            @PathVariable Long complaintId,
            @RequestParam Long adminId,
            @RequestParam String status) {

        checkAdmin(adminId);

        return complaintService.updateStatus(
            complaintId, status);
    }

    private void checkAdmin(Long adminId) {

        User admin = userRepository.findById(adminId)
                .orElseThrow(() ->
                    new RuntimeException("Admin not found"));

        if (!"ADMIN".equals(admin.getRole())) {
            throw new RuntimeException("Access denied");
        }
    }
}

