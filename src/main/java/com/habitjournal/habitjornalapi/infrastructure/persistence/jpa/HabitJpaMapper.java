package com.habitjournal.habitjornalapi.infrastructure.persistence.jpa;

import com.habitjournal.habitjornalapi.domain.Habit;
import com.habitjournal.habitjornalapi.domain.LogEntry;
import com.habitjournal.habitjornalapi.infrastructure.persistence.jpa.entity.HabitEntity;
import com.habitjournal.habitjornalapi.infrastructure.persistence.jpa.entity.LogEntryEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Component
public class HabitJpaMapper {
    public HabitEntity toEntity(Habit domainHabit) {
        HabitEntity entity = new HabitEntity();
        entity.setId(domainHabit.getId());
        entity.setName(domainHabit.getName());

        if(domainHabit.getLogEntries() != null){
            List<LogEntryEntity> logEntryEntityList = domainHabit.getLogEntries().stream().map(log -> {
                LogEntryEntity logEntryEntity = new LogEntryEntity();
                logEntryEntity.setEntryDate(log.getEntryDate());
                logEntryEntity.setHabit(entity); // Vinculación bidireccional
                return logEntryEntity;
            }).collect(Collectors.toList());

            entity.setLogEntries(logEntryEntityList);
        }

        return entity;
    }

    public Habit toDomain(HabitEntity entity) {
        Habit domain = new Habit();
        domain.setId(entity.getId());
        domain.setName(entity.getName());


        if (entity.getLogEntries() != null){
            List<LogEntry> logEntryList = entity.getLogEntries().stream().map(logEntity -> {
                LogEntry logEntry = new LogEntry();
                logEntry.setEntryDate(logEntity.getEntryDate());
                return logEntry;
            }).collect(Collectors.toList());
            domain.setLogEntries(logEntryList);
        }

        return domain;
    }
}
