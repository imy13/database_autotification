package com.sqli.medicalmanagement.controller;

import com.sqli.medicalmanagement.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/visites")
@RequiredArgsConstructor
public class AttestationController {

    private final MedicalService medicalService;

    @GetMapping("/{id}/attestation")
    public ResponseEntity<byte[]> generateAttestation(@PathVariable Long id) {
        byte[] pdf = medicalService.generateAttestation(id);
        String filename = "attestation_aptitude_visite_" + id + ".pdf";
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
