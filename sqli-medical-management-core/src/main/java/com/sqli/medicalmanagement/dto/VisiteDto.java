package com.sqli.medicalmanagement.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class VisiteDto {
    private Long id;
    private Long collaborateurId;
    private String collaborateurName;
    private String collaborateurEmail;
    private Long medecinId;
    private String doctorName;
    private LocalDate date;
    private LocalTime time;
    private String status;
    private String observations;
    private String aptitude;
    private List<PrescriptionDto> prescriptions;
}
