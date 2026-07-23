package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Creneau;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreneauRepository extends JpaRepository<Creneau, Long> {
}
