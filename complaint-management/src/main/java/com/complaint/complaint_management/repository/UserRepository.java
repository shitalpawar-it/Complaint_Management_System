package com.complaint.complaint_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.complaint.complaint_management.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

    boolean existsByEmail(String email);
}
