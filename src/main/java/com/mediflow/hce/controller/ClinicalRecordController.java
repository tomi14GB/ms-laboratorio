package com.mediflow.hce.controller;

import com.mediflow.hce.model.ClinicalRecord;
import com.mediflow.hce.service.ClinicalRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/clinical-records")
@CrossOrigin(origins = "*")
public class ClinicalRecordController {

    private final ClinicalRecordService service;

    public ClinicalRecordController(ClinicalRecordService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ClinicalRecord>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicalRecord> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ClinicalRecord> create(@RequestBody Map<String, String> request) {

        ClinicalRecord record = service.createRecord(
                request.get("patientId"),
                request.get("documentType"),
                request.get("description"),
                request.get("content"),
                request.get("practitioner"),
                request.get("institution")
        );

        return ResponseEntity.ok(record);
    }
}
