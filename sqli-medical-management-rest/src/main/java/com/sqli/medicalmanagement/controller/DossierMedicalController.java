package com.sqli.medicalmanagement.controller;

import com.sqli.medicalmanagement.dto.DocumentMedicalDto;
import com.sqli.medicalmanagement.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/dossiers")
@RequiredArgsConstructor
public class DossierMedicalController {

    private final MedicalService medicalService;

    @GetMapping("/collaborateur/{id}")
    public ResponseEntity<com.sqli.medicalmanagement.dto.DossierMedicalDto> getDossierByCollabId(
            @PathVariable Long id) {
        var dossier = medicalService.getDossierByCollaborateurId(id);
        if (dossier == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dossier);
    }

    @GetMapping("/{dossierId}/documents")
    public ResponseEntity<List<DocumentMedicalDto>> getDocuments(@PathVariable Long dossierId) {
        return ResponseEntity.ok(medicalService.getDocuments(dossierId));
    }

    @PostMapping("/{dossierId}/documents")
    public ResponseEntity<DocumentMedicalDto> uploadDocument(
            @PathVariable Long dossierId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type) throws IOException {
        return ResponseEntity.ok(medicalService.uploadDocument(dossierId, file.getOriginalFilename(), type, file));
    }

    @DeleteMapping("/documents/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable Long id) {
        medicalService.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/documents/{id}/download")
    public ResponseEntity<byte[]> downloadDocument(@PathVariable Long id) throws IOException {
        byte[] content = medicalService.downloadDocument(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"document\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(content);
    }
}
