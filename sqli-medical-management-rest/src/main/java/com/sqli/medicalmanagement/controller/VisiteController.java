package com.sqli.medicalmanagement.controller;

import com.sqli.medicalmanagement.dto.VisiteDto;
import com.sqli.medicalmanagement.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/visites")
@RequiredArgsConstructor
public class VisiteController {

    private final MedicalService medicalService;

    @GetMapping
    public ResponseEntity<List<VisiteDto>> getAllVisites() {
        return ResponseEntity.ok(medicalService.getAllVisites());
    }

    @GetMapping("/collaborateur/{id}")
    public ResponseEntity<List<VisiteDto>> getVisitesByCollaborateur(@PathVariable Long id) {
        return ResponseEntity.ok(medicalService.getVisitesByCollaborateur(id));
    }

    @PostMapping
    public ResponseEntity<VisiteDto> createVisite(@RequestBody VisiteDto visiteDto) {
        return ResponseEntity.ok(medicalService.createVisite(visiteDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VisiteDto> updateVisite(@PathVariable Long id, @RequestBody VisiteDto visiteDto) {
        return ResponseEntity.ok(medicalService.updateVisite(id, visiteDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVisite(@PathVariable Long id) {
        medicalService.deleteVisite(id);
        return ResponseEntity.noContent().build();
    }
}
