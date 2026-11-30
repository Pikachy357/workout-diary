package io.github.pikachy357.workoutdiary.dto;

import java.util.List;

public record ExerciseRequest(String name, String description, List<ExerciseSetRequest> sets) {}
