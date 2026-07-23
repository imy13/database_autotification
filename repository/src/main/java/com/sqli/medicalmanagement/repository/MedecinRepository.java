package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {
}
