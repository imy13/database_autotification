package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Visite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public interface VisiteRepository extends JpaRepository<Visite, Long> {
    boolean existsByMedecinIdAndDateAndTimeAndStatusNot(Long medecinId, LocalDate date, LocalTime time, String status);
}
