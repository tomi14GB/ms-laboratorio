package com.mediflow.lab.config;

import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionManager {

    private static DatabaseConnectionManager instance;

    public DatabaseConnectionManager() {
        instance = this;
    }

    public static synchronized DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }
}
