package com.habitjournal.habitjornalapi.infrastructure.persistence.jpa.repository;

import com.habitjournal.habitjornalapi.infrastructure.persistence.jpa.entity.HabitEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HabitJpaRepository extends JpaRepository<HabitEntity, Long> {
    Optional<HabitEntity> findByName(String name);
}
