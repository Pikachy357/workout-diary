package io.github.pikachy357.workoutdiary.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record ExerciseRequest(@NotBlank String name, @NotBlank String description, @NotEmpty List<@Valid ExerciseSetRequest> sets) {}
