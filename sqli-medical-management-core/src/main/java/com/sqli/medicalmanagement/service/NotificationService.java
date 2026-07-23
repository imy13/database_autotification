package com.sqli.medicalmanagement.service;

import com.sqli.medicalmanagement.domaine.entity.Notification;
import com.sqli.medicalmanagement.dto.NotificationDto;
import com.sqli.medicalmanagement.repository.NotificationRepository;
import com.sqli.medicalmanagement.repository.UserRepository;
import com.sqli.medicalmanagement.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Transactional
    public void createNotification(com.sqli.medicalmanagement.domaine.entity.User user, String type, String title, String description) {
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setType(type);
        notification.setTitle(title);
        notification.setDescription(description);
        notification.setTime(java.time.LocalDateTime.now());
        notification.setNew(true);
        notificationRepository.save(notification);
    }

    @Transactional
    public NotificationDto createNotificationFromDto(NotificationDto dto) {
        com.sqli.medicalmanagement.domaine.entity.User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new BusinessException(400, "Utilisateur non trouvé"));
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setType(dto.getType());
        notification.setTitle(dto.getTitle());
        notification.setDescription(dto.getDescription());
        notification.setTime(java.time.LocalDateTime.now());
        notification.setNew(true);
        return toDto(notificationRepository.save(notification));
    }

    @Transactional
    public void markAllAsRead() {
        List<Notification> unread = notificationRepository.findAll().stream()
                .filter(Notification::isNew)
                .toList();
        unread.forEach(n -> n.setNew(false));
        notificationRepository.saveAll(unread);
    }

    @Transactional(readOnly = true)
    public List<NotificationDto> getUserNotifications(Long userId) {
        return notificationRepository.findAll().stream()
                .filter(n -> n.getUser().getId().equals(userId))
                .map(this::toDto)
                .toList();
    }
    
    @Transactional(readOnly = true)
    public List<NotificationDto> getAllNotifications() {
        return notificationRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    private NotificationDto toDto(Notification notification) {
        NotificationDto dto = new NotificationDto();
        dto.setId(notification.getId());
        dto.setUserId(notification.getUser().getId());
        dto.setType(notification.getType());
        dto.setTitle(notification.getTitle());
        dto.setDescription(notification.getDescription());
        dto.setTime(notification.getTime());
        dto.setNew(notification.isNew());
        return dto;
    }
}
