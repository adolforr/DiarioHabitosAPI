package com.habitjournal.habitjornalapi.domain;

import lombok.Data;

import java.util.List;

@Data
public class Habit {
    private Long id;
    private String name;
    private List<LogEntry> logEntries;

    // Validaciones dentro del POJO
    public boolean hasValidName() {
        return name != null && !name.trim().isEmpty() && name.trim().length() >= 5;
    }
}
