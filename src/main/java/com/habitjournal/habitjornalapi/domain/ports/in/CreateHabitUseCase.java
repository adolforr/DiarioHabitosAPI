package com.habitjournal.habitjornalapi.domain.ports.in;

import com.habitjournal.habitjornalapi.domain.Habit;

public interface CreateHabitUseCase {

    Habit createHabit(Habit habit);

}
