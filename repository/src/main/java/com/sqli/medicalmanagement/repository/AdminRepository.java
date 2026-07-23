package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
