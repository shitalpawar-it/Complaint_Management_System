package com.complaint.complaint_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.complaint.complaint_management.entity.User;
import com.complaint.complaint_management.entity.Complaint;
import com.complaint.complaint_management.repository.UserRepository;
import com.complaint.complaint_management.repository.ComplaintRepository;
import com.complaint.complaint_management.dto.ComplaintRequest;
import com.complaint.complaint_management.dto.ComplaintResponse;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;

    public ComplaintService(
            ComplaintRepository complaintRepository,
            UserRepository userRepository) {

        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
    }

    public ComplaintResponse submitComplaint(
            ComplaintRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        Complaint complaint = new Complaint();

        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setCategory(request.getCategory());
        complaint.setUser(user);

        Complaint saved = complaintRepository.save(complaint);

        return convertToResponse(saved);
    }

    public List<ComplaintResponse> getMyComplaints(Long userId) {

        return complaintRepository.findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<ComplaintResponse> getAllComplaints() {

        return complaintRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public ComplaintResponse updateStatus(
            Long complaintId, String status) {

        if (!List.of("PENDING", "IN_PROGRESS", "RESOLVED")
                .contains(status)) {
            throw new RuntimeException("Invalid complaint status");
        }

        Complaint complaint = complaintRepository
                .findById(complaintId)
                .orElseThrow(() ->
                    new RuntimeException("Complaint not found"));

        complaint.setStatus(status);

        Complaint updated = complaintRepository.save(complaint);

        return convertToResponse(updated);
    }

    private ComplaintResponse convertToResponse(
            Complaint complaint) {

        return new ComplaintResponse(
            complaint.getId(),
            complaint.getTitle(),
            complaint.getDescription(),
            complaint.getCategory(),
            complaint.getStatus(),
            complaint.getCreatedAt(),
            complaint.getUser().getName()
        );
    }
}
