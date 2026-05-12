package com.mediflow.lab.observer;

import java.time.LocalDateTime;

public class LabEvent {

    public enum EventType {
        ORDER_CREATED,
        ORDER_IN_PROGRESS,
        RESULT_READY,
        ORDER_CANCELLED,
        URGENT_ALERT
    }

    private final EventType type;
    private final Long orderId;
    private final String patientId;
    private final String testName;
    private final String message;
    private final LocalDateTime timestamp;

    public LabEvent(
            EventType type,
            Long orderId,
            String patientId,
            String testName,
            String message
    ) {
        this.type = type;
        this.orderId = orderId;
        this.patientId = patientId;
        this.testName = testName;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public EventType getType() {
        return type;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getTestName() {
        return testName;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format(
                "[%s] %s - Orden #%d - Paciente: %s - %s",
                timestamp,
                type,
                orderId,
                patientId,
                message
        );
    }
}