package com.habitjournal.habitjornalapi.application;

import com.habitjournal.habitjornalapi.domain.Habit;
import com.habitjournal.habitjornalapi.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habitjornalapi.domain.ports.out.HabitRepositoryPort;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class HabitService implements CreateHabitUseCase {
    private final HabitRepositoryPort habitRepositoryPort;

    @Override
    public Habit createHabit(Habit habit) {

        habitRepositoryPort.findByName(habit.getName()).ifPresent(
                existingHabit -> {
                        throw new IllegalArgumentException("A habit with the name '" + habit.getName() + "' already exists.");
                    }
        );

        if (!habit.hasValidName()) {
            throw new IllegalArgumentException("Habit name must be at least 5 characters long and not empty.");
        }

        return habitRepositoryPort.saveHabit(habit);
    }
}
