package com.complaint.complaint_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.complaint.complaint_management.entity.Complaint;

public interface ComplaintRepository
        extends JpaRepository<Complaint, Long> {

    List<Complaint> findByUserId(Long userId);
}
