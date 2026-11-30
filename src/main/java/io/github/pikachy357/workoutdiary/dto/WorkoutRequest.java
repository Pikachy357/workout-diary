package io.github.pikachy357.workoutdiary.dto;

import java.time.LocalDate;
import java.util.List;

public record WorkoutRequest (LocalDate workoutDate, String name, List<ExerciseRequest> exercises){}
