package com.sqli.medicalmanagement.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationDto {
    private Long id;
    private Long userId;
    private String type;
    private String title;
    private String description;
    private LocalDateTime time;
    private boolean isNew;
}
