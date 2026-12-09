package io.github.pikachy357.workoutdiary.controller;

import io.github.pikachy357.workoutdiary.dto.ExerciseRequest;
import io.github.pikachy357.workoutdiary.dto.ExerciseSetRequest;
import io.github.pikachy357.workoutdiary.dto.WorkoutRequest;
import io.github.pikachy357.workoutdiary.dto.WorkoutResponse;
import io.github.pikachy357.workoutdiary.mapper.WorkoutMapper;
import io.github.pikachy357.workoutdiary.model.Exercise;
import io.github.pikachy357.workoutdiary.model.ExerciseSet;
import io.github.pikachy357.workoutdiary.model.Workout;
import io.github.pikachy357.workoutdiary.storage.JdbcWorkoutStorage;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class WorkoutController {
    private final JdbcWorkoutStorage storage;

    public WorkoutController (JdbcWorkoutStorage storage){
        this.storage = storage;
    }

    @GetMapping("/workouts")
    public List<WorkoutResponse> getWorkouts() throws SQLException {
        return storage.loadAll().stream()
                .map(WorkoutMapper::toResponse)
                .toList();
    }
    @PostMapping("/workouts")
    @ResponseStatus(HttpStatus.CREATED)
    public void createWorkout( @Valid @RequestBody WorkoutRequest request) throws SQLException{
        List<Exercise> exercises = new ArrayList<>();
        for(ExerciseRequest exerciseRequest: request.exercises()){
            List<ExerciseSet> sets = new ArrayList<>();
            for (ExerciseSetRequest exerciseSetRequest: exerciseRequest.sets()){
                sets.add(new ExerciseSet(exerciseSetRequest.weight(), exerciseSetRequest.reps(),exerciseSetRequest.difficulty(), exerciseSetRequest.comment()));
            }
            exercises.add(new Exercise(exerciseRequest.name(),exerciseRequest.description(),sets));
        }
        Workout workout = new Workout(request.workoutDate(), request.name(), exercises);
        storage.save(workout);
    }

    @GetMapping("/workouts/{id}")
    public ResponseEntity<WorkoutResponse> getWorkoutById(
            @PathVariable("id") long id
    ) throws SQLException{
            return ResponseEntity.of(
                    storage.findById(id)
                            .map(WorkoutMapper::toResponse)
            );
    }
}