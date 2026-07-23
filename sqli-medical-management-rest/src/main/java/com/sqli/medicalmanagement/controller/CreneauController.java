package com.sqli.medicalmanagement.controller;

import com.sqli.medicalmanagement.dto.CreneauDto;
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
import java.util.Map;

@RestController
@RequestMapping("/api/creneaux")
@RequiredArgsConstructor
public class CreneauController {

    private final MedicalService medicalService;

    @GetMapping
    public ResponseEntity<List<CreneauDto>> getAllCreneaux() {
        return ResponseEntity.ok(medicalService.getAllCreneaux());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<CreneauDto>> getCreneauxDisponibles() {
        return ResponseEntity.ok(medicalService.getCreneauxDisponibles());
    }

    @PostMapping
    public ResponseEntity<CreneauDto> createCreneau(@RequestBody CreneauDto dto) {
        return ResponseEntity.ok(medicalService.createCreneau(dto));
    }

    @PostMapping("/{id}/reserver")
    public ResponseEntity<VisiteDto> reserverCreneau(
            @PathVariable Long id,
            @RequestBody Map<String, Long> body) {
        Long collaborateurId = body.get("collaborateurId");
        return ResponseEntity.ok(medicalService.reserverCreneau(id, collaborateurId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CreneauDto> updateCreneau(@PathVariable Long id, @RequestBody CreneauDto dto) {
        return ResponseEntity.ok(medicalService.updateCreneau(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCreneau(@PathVariable Long id) {
        medicalService.deleteCreneau(id);
        return ResponseEntity.noContent().build();
    }
}
