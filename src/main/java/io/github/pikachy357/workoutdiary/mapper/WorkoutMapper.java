package io.github.pikachy357.workoutdiary.mapper;

import io.github.pikachy357.workoutdiary.dto.*;
import io.github.pikachy357.workoutdiary.model.Exercise;
import io.github.pikachy357.workoutdiary.model.ExerciseSet;
import io.github.pikachy357.workoutdiary.model.Workout;


public class WorkoutMapper {

    public static ExerciseSetResponse toResponse(ExerciseSet set) {
        return new ExerciseSetResponse(set.getWeight(), set.getReps(), set.getDifficulty(),set.getComment());
    }

    public static ExerciseResponse toResponse(Exercise exercise) {
        return new ExerciseResponse(
                exercise.getName(),
                exercise.getDescription(),
                exercise.getTotalVolume(),
                exercise.getMaxWeight(),
                exercise.getAverageDifficulty(),
                exercise.getSets().stream()
                        .map(WorkoutMapper::toResponse)
                        .toList()
        );
    }

    public static WorkoutResponse toResponse(Workout workout){
        return new WorkoutResponse(
                workout.getId(),
                workout.getWorkoutDate(),
                workout.getName(),
                workout.getTotalVolume(),
                workout.getExercises().stream()
                        .map(WorkoutMapper::toResponse)
                        .toList()
        );
    }

    public static Workout toModel(WorkoutRequest request) {
        return new Workout(
                request.workoutDate(),
                request.name(),
                request.exercises()
                        .stream()
                        .map(WorkoutMapper::toModel)
                        .toList());
    }

    public static Exercise toModel(ExerciseRequest exerciseRequest) {
        return new Exercise(exerciseRequest.name(),
                exerciseRequest.description(),
                exerciseRequest.sets().stream()
                        .map(WorkoutMapper::toModel)
                        .toList());
    }

    public static ExerciseSet toModel(ExerciseSetRequest exerciseSetRequest) {
        return new ExerciseSet(exerciseSetRequest.weight(),
                exerciseSetRequest.reps(),
                exerciseSetRequest.difficulty(),
                exerciseSetRequest.comment());
    }
}