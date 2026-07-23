package com.sqli.medicalmanagement.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DocumentMedicalDto {
    private Long id;
    private String name;
    private String type;
    private LocalDate date;
    private String url;
}
