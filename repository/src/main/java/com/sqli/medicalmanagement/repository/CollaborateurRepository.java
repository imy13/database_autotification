package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Collaborateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollaborateurRepository extends JpaRepository<Collaborateur, Long> {
}
