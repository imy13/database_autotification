package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
