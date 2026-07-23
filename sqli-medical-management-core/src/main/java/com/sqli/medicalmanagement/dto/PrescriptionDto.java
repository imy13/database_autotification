package com.sqli.medicalmanagement.dto;

import lombok.Data;

@Data
public class PrescriptionDto {
    private Long id;
    private Long visiteId;
    private String medicament;
    private String posologie;
    private String duree;
}
