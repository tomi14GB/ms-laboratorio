package com.mediflow.hce.service;

import com.mediflow.hce.factory.ClinicalDocumentFactory;
import com.mediflow.hce.model.ClinicalRecord;
import com.mediflow.hce.repository.ClinicalRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClinicalRecordService {

    private final ClinicalRecordRepository repository;

    public ClinicalRecordService(ClinicalRecordRepository repository) {
        this.repository = repository;
    }

    public List<ClinicalRecord> getAll() {
        return repository.findAll();
    }

    public Optional<ClinicalRecord> getById(Long id) {
        return repository.findById(id);
    }

    public ClinicalRecord createRecord(
            String patientId,
            String documentType,
            String description,
            String content,
            String practitioner,
            String institution) {

        ClinicalRecord record = ClinicalDocumentFactory.createDocument(
                documentType,
                patientId,
                description,
                content,
                practitioner,
                institution
        );

        return repository.save(record);
    }
}
