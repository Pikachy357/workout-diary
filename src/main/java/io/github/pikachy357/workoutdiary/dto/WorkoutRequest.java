package io.github.pikachy357.workoutdiary.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public record WorkoutRequest
        (@NotNull(message = "Дата не может быть null") LocalDate workoutDate,
         @NotBlank(message = "Название тренировки не может быть пустым") String name,
         @NotEmpty(message = "Список упражнения не может быть пустым") List<@NotNull(message = "Упражнение не может быть null") @Valid ExerciseRequest> exercises){}
