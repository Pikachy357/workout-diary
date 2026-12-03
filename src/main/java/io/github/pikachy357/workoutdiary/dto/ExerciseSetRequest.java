package io.github.pikachy357.workoutdiary.dto;

import jakarta.validation.constraints.*;

public record ExerciseSetRequest(@PositiveOrZero double weight, @Positive int reps, @Max(10) @Min(1) int difficulty, @NotNull String comment) { }
