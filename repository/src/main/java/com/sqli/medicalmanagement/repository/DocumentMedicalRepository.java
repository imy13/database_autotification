package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.DocumentMedical;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentMedicalRepository extends JpaRepository<DocumentMedical, Long> {
}
