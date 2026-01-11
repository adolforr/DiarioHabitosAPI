package com.habitjournal.habitjornalapi.domain.ports.out;

import com.habitjournal.habitjornalapi.domain.Habit;

import java.util.Optional;


public interface HabitRepositoryPort {
    Habit saveHabit(Habit habit);
    Optional<Habit> findByName(String name);
}

