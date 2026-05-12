package com.mediflow.lab.observer;

public interface LabEventObserver {

    void onLabEvent(LabEvent event);

    String getObserverName();
}