package io.github.pikachy357.workoutdiary.controller;

import io.github.pikachy357.workoutdiary.dto.WorkoutRequest;
import io.github.pikachy357.workoutdiary.dto.WorkoutResponse;
import io.github.pikachy357.workoutdiary.mapper.WorkoutMapper;
import io.github.pikachy357.workoutdiary.model.Workout;
import io.github.pikachy357.workoutdiary.storage.JdbcWorkoutStorage;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.sql.SQLException;
import java.util.List;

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
    public ResponseEntity<Void> createWorkout(@Valid @RequestBody WorkoutRequest request) throws SQLException {
        Workout workout = WorkoutMapper.toModel(request);
        long id = storage.save(workout);
        return ResponseEntity.created(URI.create("/workouts/" + id)).build();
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

    @DeleteMapping("/workouts/{id}")
    public ResponseEntity<Void> deleteWorkoutById(@PathVariable("id") long id) throws SQLException{
        boolean deleted = storage.deleteById(id);
        if (deleted){
            return ResponseEntity.noContent().build();
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}