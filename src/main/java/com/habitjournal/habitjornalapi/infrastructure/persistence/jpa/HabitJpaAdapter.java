package com.habitjournal.habitjornalapi.infrastructure.persistence.jpa;

import com.habitjournal.habitjornalapi.domain.Habit;
import com.habitjournal.habitjornalapi.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habitjornalapi.infrastructure.persistence.jpa.entity.HabitEntity;
import com.habitjournal.habitjornalapi.infrastructure.persistence.jpa.repository.HabitJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class HabitJpaAdapter implements HabitRepositoryPort {

    private final HabitJpaRepository habitJpaRepository;
    private final HabitJpaMapper habitJpaMapper;

    @Override
    public Habit saveHabit(Habit habit) {

        HabitEntity habitEntity = habitJpaMapper.toEntity(habit);

        habitJpaRepository.save(habitEntity);

        return habitJpaMapper.toDomain(habitEntity);
    }

    @Override
    public Optional<Habit> findByName(String name) {
        return habitJpaRepository.findByName(name).map(habitJpaMapper::toDomain);
    }
}
