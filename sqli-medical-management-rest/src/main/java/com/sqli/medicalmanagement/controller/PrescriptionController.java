package com.sqli.medicalmanagement.controller;

import com.sqli.medicalmanagement.dto.PrescriptionDto;
import com.sqli.medicalmanagement.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/visites")
@RequiredArgsConstructor
public class PrescriptionController {

    private final MedicalService medicalService;

    @GetMapping("/{visiteId}/prescriptions")
    public ResponseEntity<List<PrescriptionDto>> getPrescriptions(@PathVariable Long visiteId) {
        return ResponseEntity.ok(medicalService.getPrescriptionsByVisite(visiteId));
    }

    @PostMapping("/{visiteId}/prescriptions")
    public ResponseEntity<PrescriptionDto> addPrescription(
            @PathVariable Long visiteId,
            @RequestBody PrescriptionDto dto) {
        return ResponseEntity.ok(medicalService.addPrescription(visiteId, dto));
    }

    @DeleteMapping("/prescriptions/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable Long id) {
        medicalService.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }
}
