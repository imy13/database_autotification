package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
}
