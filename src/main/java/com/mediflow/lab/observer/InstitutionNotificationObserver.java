package com.mediflow.lab.observer;

import org.springframework.stereotype.Component;

@Component
public class InstitutionNotificationObserver implements LabEventObserver {

    @Override
    public void onLabEvent(LabEvent event) {

        switch (event.getType()) {

            case RESULT_READY:
                System.out.println(
                        "[Notificación] Resultado listo para paciente "
                                + event.getPatientId()
                                + " - "
                                + event.getTestName()
                );
                break;

            case URGENT_ALERT:
                System.out.println(
                        "[ALERTA URGENTE] Resultado anormal: "
                                + event.getMessage()
                                + " - Paciente: "
                                + event.getPatientId()
                );
                break;

            case ORDER_CREATED:
                System.out.println(
                        "[Notificación] Nueva orden #"
                                + event.getOrderId()
                                + " creada para paciente "
                                + event.getPatientId()
                );
                break;

            default:
                break;
        }
    }

    @Override
    public String getObserverName() {
        return "InstitutionNotificationObserver";
    }
}