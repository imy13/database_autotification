package com.sqli.medicalmanagement.controller;

import com.sqli.medicalmanagement.dto.DemandeSpontaneeDto;
import com.sqli.medicalmanagement.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import com.sqli.medicalmanagement.dto.VisiteDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.io.IOException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/demandes")
@RequiredArgsConstructor
public class DemandeSpontaneeController {

    private final MedicalService medicalService;

    @GetMapping
    public ResponseEntity<List<DemandeSpontaneeDto>> getAllDemandes() {
        return ResponseEntity.ok(medicalService.getAllDemandes());
    }

    @GetMapping("/collaborateur/{id}")
    public ResponseEntity<List<DemandeSpontaneeDto>> getDemandesByCollaborateur(@PathVariable Long id) {
        return ResponseEntity.ok(medicalService.getDemandesByCollaborateur(id));
    }

    @PostMapping
    public ResponseEntity<DemandeSpontaneeDto> createDemande(@RequestBody DemandeSpontaneeDto dto) {
        return ResponseEntity.ok(medicalService.createDemande(dto));
    }

    @PostMapping("/{id}/accept")
    public ResponseEntity<Void> acceptDemande(@PathVariable Long id, @RequestBody VisiteDto visiteDto) {
        medicalService.acceptDemande(id, visiteDto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/refuse")
    public ResponseEntity<Void> refuseDemande(@PathVariable Long id, @RequestParam String reason) {
        medicalService.refuseDemande(id, reason);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/attachments/{filename}")
    public ResponseEntity<byte[]> downloadAttachment(@PathVariable String filename) throws IOException {
        byte[] content = medicalService.downloadFile(filename);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(content);
    }
}
