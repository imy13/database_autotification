package com.sqli.medicalmanagement.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DemandeSpontaneeDto {
    private Long id;
    private Long collaborateurId;
    private String collaborateurName;
    private String collaborateurEmail;
    private String motif;
    private String description;
    private LocalDate date;
    private String status;
    private String refusalReason;
    private String attachmentUrl;
}
