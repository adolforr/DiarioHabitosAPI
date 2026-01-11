package com.habitjournal.habitjornalapi.application.exceptions;

public class DuplicateHabitException extends RuntimeException {
    public DuplicateHabitException(String name) {

        super("El hábito '"+ name +"' ya existe. No se permiten hábitos duplicados.");

    }
}
