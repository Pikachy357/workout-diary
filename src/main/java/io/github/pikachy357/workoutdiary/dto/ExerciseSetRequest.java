package io.github.pikachy357.workoutdiary.dto;

import jakarta.validation.constraints.*;

public record ExerciseSetRequest(@PositiveOrZero(message = "Вес не может быть отрицательным") double weight,
                                 @Positive(message = "повторения не могут быть <=0") int reps,
                                 @Min(value = 1, message = "Сложность не может быть меньше 1")
                                 @Max(value = 10, message = "Сложность не может быть больше 10") int difficulty,
                                 @NotNull(message = "Коментарий не может быть null") String comment) { }
