package io.github.pikachy357.workoutdiary.controller;

import io.github.pikachy357.workoutdiary.dto.ExerciseRequest;
import io.github.pikachy357.workoutdiary.dto.ExerciseSetRequest;
import io.github.pikachy357.workoutdiary.dto.WorkoutRequest;
import io.github.pikachy357.workoutdiary.model.Exercise;
import io.github.pikachy357.workoutdiary.model.ExerciseSet;
import io.github.pikachy357.workoutdiary.model.Workout;
import io.github.pikachy357.workoutdiary.storage.JdbcWorkoutStorage;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class WorkoutController {
    private final JdbcWorkoutStorage storage;

    public WorkoutController (JdbcWorkoutStorage storage){
        this.storage = storage;
    }

    @GetMapping("/workouts")
    public List<Workout> getWorkouts() throws SQLException {
        return storage.loadAll();
    }
    @PostMapping("/workouts")
    public void createWorkout(@RequestBody WorkoutRequest request) throws SQLException{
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
}