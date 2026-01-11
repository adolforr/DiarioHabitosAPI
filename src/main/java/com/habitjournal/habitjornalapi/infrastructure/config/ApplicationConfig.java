package com.habitjournal.habitjornalapi.infrastructure.config;

import com.habitjournal.habitjornalapi.application.HabitService;
import com.habitjournal.habitjornalapi.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habitjornalapi.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habitjornalapi.infrastructure.persistence.jpa.HabitJpaAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public HabitRepositoryPort habitRepositoryPort(HabitJpaAdapter habitJpaAdapter) {
        return habitJpaAdapter;
    }

    @Bean
    public CreateHabitUseCase createHabitUseCase(HabitRepositoryPort habitRepositoryPort) {
        return new HabitService(habitRepositoryPort);
    }
}
