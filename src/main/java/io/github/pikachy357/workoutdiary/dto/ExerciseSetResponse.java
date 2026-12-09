package io.github.pikachy357.workoutdiary.dto;

public record ExerciseSetResponse(double weight,
                                  int reps,
                                  int difficulty,
                                  String comment) { }
