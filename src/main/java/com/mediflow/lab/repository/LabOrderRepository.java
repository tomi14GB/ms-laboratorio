package com.mediflow.lab.repository;

import com.mediflow.lab.model.LabOrder;
import com.mediflow.lab.model.LabOrder.OrderStatus;
import com.mediflow.lab.model.LabOrder.Priority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabOrderRepository
        extends JpaRepository<LabOrder, Long> {

    List<LabOrder> findByPatientIdOrderByOrderDateDesc(
            String patientId
    );

    List<LabOrder> findByPatientIdAndStatus(
            String patientId,
            OrderStatus status
    );

    List<LabOrder> findByStatusAndPriority(
            OrderStatus status,
            Priority priority
    );

    List<LabOrder> findByRequestingInstitution(
            String institution
    );

    long countByStatus(OrderStatus status);
}