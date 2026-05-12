package com.mediflow.lab.observer;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class AuditLogObserver implements LabEventObserver {

    private final List<String> auditLog =
            Collections.synchronizedList(new ArrayList<>());

    @Override
    public void onLabEvent(LabEvent event) {

        String logEntry = String.format(
                "[AUDIT] %s | Tipo: %s | Orden: %d | Paciente: %s | %s",
                event.getTimestamp(),
                event.getType(),
                event.getOrderId(),
                event.getPatientId(),
                event.getMessage()
        );

        auditLog.add(logEntry);

        System.out.println(logEntry);
    }

    @Override
    public String getObserverName() {
        return "AuditLogObserver";
    }

    public List<String> getAuditLog() {
        return Collections.unmodifiableList(auditLog);
    }

    public int getLogSize() {
        return auditLog.size();
    }
}