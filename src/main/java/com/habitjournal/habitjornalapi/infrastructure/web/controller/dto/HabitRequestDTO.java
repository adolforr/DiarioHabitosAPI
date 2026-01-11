package com.habitjournal.habitjornalapi.infrastructure.web.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HabitRequestDTO {

    @NotBlank(message = "Habit name must not be blank")
    private String name;
    private List<LocalDateTime> logDates;
}
