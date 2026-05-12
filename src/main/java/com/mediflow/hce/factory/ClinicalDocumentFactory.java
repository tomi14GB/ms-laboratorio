package com.mediflow.hce.factory;

import com.mediflow.hce.model.ClinicalRecord;

import java.time.LocalDateTime;

public class ClinicalDocumentFactory {

    public static ClinicalRecord createDocument(
            String type,
            String patientId,
            String description,
            String content,
            String practitioner,
            String institution) {

        ClinicalRecord record = new ClinicalRecord(
                patientId, type, description, LocalDateTime.now()
        );

        record.setContent(content);
        record.setPractitioner(practitioner);
        record.setInstitution(institution);

        return record;
    }
}
