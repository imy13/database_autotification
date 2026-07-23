package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.DossierMedical;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DossierMedicalRepository extends JpaRepository<DossierMedical, Long> {
}
