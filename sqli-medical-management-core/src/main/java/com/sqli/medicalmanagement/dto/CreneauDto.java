package com.sqli.medicalmanagement.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CreneauDto {
    private Long id;
    private Long medecinId;
    private String doctorName;
    private LocalDate date;
    private LocalTime time;
    private boolean available;
}
