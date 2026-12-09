package io.github.pikachy357.workoutdiary.dto;


import java.util.List;

public record ExerciseResponse
        (String name,
         String description,
         double totalVolume,
         double maxWeight,
         double averageDifficulty,
         List<ExerciseSetResponse> sets) {}

