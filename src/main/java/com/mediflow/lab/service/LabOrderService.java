package com.mediflow.lab.service;

import com.mediflow.lab.model.LabOrder;
import com.mediflow.lab.model.LabOrder.OrderStatus;
import com.mediflow.lab.model.LabOrder.Priority;
import com.mediflow.lab.observer.*;
import com.mediflow.lab.repository.LabOrderRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LabOrderService {

    private final LabOrderRepository repository;

    private final LabEventPublisher eventPublisher;

    private final InstitutionNotificationObserver notificationObserver;

    private final AuditLogObserver auditObserver;

    public LabOrderService(
            LabOrderRepository repository,
            LabEventPublisher eventPublisher,
            InstitutionNotificationObserver notificationObserver,
            AuditLogObserver auditObserver
    ) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
        this.notificationObserver = notificationObserver;
        this.auditObserver = auditObserver;
    }

    @PostConstruct
    public void init() {

        eventPublisher.subscribe(notificationObserver);

        eventPublisher.subscribe(auditObserver);
    }

    public LabOrder createOrder(
            String patientId,
            String testCode,
            String testName,
            String doctor,
            String institution,
            String priorityStr
    ) {

        Priority priority =
                Priority.valueOf(priorityStr.toUpperCase());

        LabOrder order = new LabOrder(
                patientId,
                testCode,
                testName,
                doctor,
                priority
        );

        order.setRequestingInstitution(institution);

        LabOrder saved = repository.save(order);

        eventPublisher.publish(
                new LabEvent(
                        LabEvent.EventType.ORDER_CREATED,
                        saved.getId(),
                        patientId,
                        testName,
                        "Nueva orden creada"
                )
        );

        return saved;
    }

    public Optional<LabOrder> registerResult(
            Long orderId,
            String value,
            String unit,
            String referenceRange,
            boolean isAbnormal
    ) {

        return repository.findById(orderId).map(order -> {

            order.setResultValue(value);
            order.setResultUnit(unit);
            order.setReferenceRange(referenceRange);
            order.setIsAbnormal(isAbnormal);

            order.setStatus(OrderStatus.COMPLETED);

            order.setResultDate(LocalDateTime.now());

            LabOrder updated = repository.save(order);

            LabEvent.EventType eventType =
                    (isAbnormal
                            && order.getPriority() == Priority.URGENT)
                            ? LabEvent.EventType.URGENT_ALERT
                            : LabEvent.EventType.RESULT_READY;

            eventPublisher.publish(
                    new LabEvent(
                            eventType,
                            orderId,
                            order.getPatientId(),
                            order.getTestName(),
                            "Resultado registrado"
                    )
            );

            return updated;
        });
    }

    public List<LabOrder> getOrdersByPatient(
            String patientId
    ) {
        return repository
                .findByPatientIdOrderByOrderDateDesc(patientId);
    }

    public List<LabOrder> getPendingUrgentOrders() {

        return repository.findByStatusAndPriority(
                OrderStatus.PENDING,
                Priority.URGENT
        );
    }

    public Optional<LabOrder> getOrderById(Long id) {

        return repository.findById(id);
    }
}