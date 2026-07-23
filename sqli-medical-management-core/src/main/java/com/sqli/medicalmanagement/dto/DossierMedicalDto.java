package com.sqli.medicalmanagement.dto;

import lombok.Data;
import java.util.List;

@Data
public class DossierMedicalDto {
    private Long id;
    private Long collaborateurId;
    private List<AntecedentDto> antecedents;
    private List<DocumentMedicalDto> documents;
}
