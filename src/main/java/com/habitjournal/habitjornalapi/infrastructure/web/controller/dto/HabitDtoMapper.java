package com.habitjournal.habitjornalapi.infrastructure.web.controller.dto;

import com.habitjournal.habitjornalapi.domain.Habit;
import com.habitjournal.habitjornalapi.domain.LogEntry;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class HabitDtoMapper {

    public Habit toDomain(HabitRequestDTO dto) {
        Habit habit = new Habit();
        habit.setName(dto.getName());
        if (dto.getLogDates() != null) {
            List<LogEntry> logEntries = dto.getLogDates().stream()
                    .map(date -> {
                        LogEntry logEntry = new LogEntry();
                        logEntry.setEntryDate(date);
                        return logEntry;
                    })
                    .toList();
            habit.setLogEntries(logEntries);
        }
        return habit;
    }

    public HabitResponseDTO toResponse(Habit habit) {
        List<LocalDateTime> logDates = habit.getLogEntries().stream()
                .map(LogEntry::getEntryDate)
                .toList();
        return new HabitResponseDTO(habit.getId(), habit.getName(), logDates);
    }

}
