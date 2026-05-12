package com.mediflow.lab.observer;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class LabEventPublisher {

    private final List<LabEventObserver> observers =
            new CopyOnWriteArrayList<>();

    public void subscribe(LabEventObserver observer) {

        observers.add(observer);

        System.out.println(
                "[EventPublisher] Suscriptor registrado: "
                        + observer.getObserverName()
        );
    }

    public void unsubscribe(LabEventObserver observer) {
        observers.remove(observer);
    }

    public void publish(LabEvent event) {

        System.out.println(
                "[EventPublisher] Publicando evento: " + event
        );

        for (LabEventObserver observer : observers) {

            try {
                observer.onLabEvent(event);

            } catch (Exception e) {

                System.err.println(
                        "[EventPublisher] Error en observer '"
                                + observer.getObserverName()
                                + "': "
                                + e.getMessage()
                );
            }
        }
    }

    public int getSubscriberCount() {
        return observers.size();
    }
}