package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.DemandeSpontanee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DemandeSpontaneeRepository extends JpaRepository<DemandeSpontanee, Long> {
}
