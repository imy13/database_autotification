package com.sqli.medicalmanagement.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AntecedentDto {
    private Long id;
    private String type;
    private String description;
    private LocalDate date;
}
