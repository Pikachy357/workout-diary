package io.github.pikachy357.workoutdiary.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ExerciseRequest
        (@NotBlank(message = "Имя не может быть пустым") String name,
         @NotBlank(message = "Описание не может быть пустым") String description,
         @NotEmpty(message = "Список подходов не может быть пустым") List<@NotNull(message = "Подход не может быть null") @Valid ExerciseSetRequest> sets) {}
