package com.mediflow.lab.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "lab_orders")
public class LabOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "patient_id", nullable = false)
    private String patientId;

    @NotBlank
    @Column(name = "test_code", nullable = false)
    private String testCode;

    @NotBlank
    @Column(name = "test_name", nullable = false)
    private String testName;

    @Column(name = "requesting_doctor")
    private String requestingDoctor;

    @Column(name = "requesting_institution")
    private String requestingInstitution;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private Priority priority = Priority.NORMAL;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(name = "result_value")
    private String resultValue;

    @Column(name = "result_unit")
    private String resultUnit;

    @Column(name = "reference_range")
    private String referenceRange;

    @Column(name = "is_abnormal")
    private Boolean isAbnormal = false;

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    @Column(name = "result_date")
    private LocalDateTime resultDate;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum Priority {
        URGENT, NORMAL, ROUTINE
    }

    public enum OrderStatus {
        PENDING, IN_PROGRESS, COMPLETED, CANCELLED
    }

    public LabOrder() {}

    public LabOrder(String patientId, String testCode, String testName,
                    String requestingDoctor, Priority priority) {
        this.patientId = patientId;
        this.testCode = testCode;
        this.testName = testName;
        this.requestingDoctor = requestingDoctor;
        this.priority = priority;
        this.status = OrderStatus.PENDING;
        this.orderDate = LocalDateTime.now();
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.orderDate == null) this.orderDate = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getTestCode() { return testCode; }
    public void setTestCode(String testCode) { this.testCode = testCode; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }
    public String getRequestingDoctor() { return requestingDoctor; }
    public void setRequestingDoctor(String d) { this.requestingDoctor = d; }
    public String getRequestingInstitution() { return requestingInstitution; }
    public void setRequestingInstitution(String i) { this.requestingInstitution = i; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public String getResultValue() { return resultValue; }
    public void setResultValue(String v) { this.resultValue = v; }
    public String getResultUnit() { return resultUnit; }
    public void setResultUnit(String u) { this.resultUnit = u; }
    public String getReferenceRange() { return referenceRange; }
    public void setReferenceRange(String r) { this.referenceRange = r; }
    public Boolean getIsAbnormal() { return isAbnormal; }
    public void setIsAbnormal(Boolean a) { this.isAbnormal = a; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public LocalDateTime getResultDate() { return resultDate; }
    public void setResultDate(LocalDateTime d) { this.resultDate = d; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
