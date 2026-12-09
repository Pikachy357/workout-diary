package io.github.pikachy357.workoutdiary.dto;

import java.time.LocalDate;
import java.util.List;

public record WorkoutResponse(
        Long id,
        LocalDate workoutDate,
        String name,
        double totalVolume,
        List<ExerciseResponse> exercises
) { }
