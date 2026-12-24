package io.github.pikachy357.workoutdiary.storage;

import io.github.pikachy357.workoutdiary.model.Exercise;
import io.github.pikachy357.workoutdiary.model.ExerciseSet;
import io.github.pikachy357.workoutdiary.model.Workout;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class JdbcWorkoutStorage {
    public JdbcWorkoutStorage(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }
    private final String url;
    private final String user;
    private final String password;

    public List<Workout> loadAll() throws SQLException{
        try (Connection connection = DriverManager.getConnection(url, user, password);) {
            return loadWorkouts(connection);
        }
    }

    public Optional<Workout> findById(long id) throws SQLException {
        String sql = "SELECT * FROM workouts WHERE id = ?";
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try (ResultSet rows = statement.executeQuery();){
                if (rows.next()){
                    long workoutId = rows.getLong("id");
                    LocalDate date = rows.getObject("workout_date", LocalDate.class);
                    String name = rows.getString("name");
                    Workout workout = new Workout(workoutId, date, name, loadExercise(connection, workoutId));
                    return Optional.of(workout);
                } else {
                    return Optional.empty();
                }
            }
        }
    }

    private List<Workout> loadWorkouts(Connection connection) throws SQLException {
        String sql = "SELECT * FROM workouts ORDER BY id";
        List<Workout> workouts = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                long workoutsId = rows.getLong("id");
                LocalDate date = rows.getObject("workout_date", LocalDate.class);
                String name = rows.getString("name");
                workouts.add(new Workout(workoutsId, date, name, loadExercise(connection, workoutsId)));
            }
        }
        return workouts;
    }

    public List<Exercise> loadExercise(Connection connection, long id) throws SQLException{
        String sql = "SELECT * FROM exercises WHERE workout_id = ? ORDER BY id";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try (ResultSet rows = statement.executeQuery()){
                List <Exercise> exercises = new ArrayList<>();
                while (rows.next()) {
                long exerciseId = rows.getLong("id");
                String name = rows.getString("name");
                String description = rows.getString("description");
                    exercises.add( new Exercise(name, description, loadSet(connection, exerciseId)));
                }
                return exercises;
            }
        }
    }

    public List<ExerciseSet> loadSet(Connection connection, long id) throws SQLException{
        String sql = "SELECT * FROM exercise_sets WHERE exercise_id = ? ORDER BY id";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try (ResultSet rows = statement.executeQuery()){
                List<ExerciseSet> sets = new ArrayList<>();
                while (rows.next()) {
                double weight = rows.getDouble("weight");
                int reps = rows.getInt("reps");
                int difficulty = rows.getInt("difficulty");
                String comment = rows.getString("comment");
                    sets.add(new ExerciseSet(weight,reps,difficulty,comment));
                }
                return sets;
            }
        }
    }

    public long save(Workout workout) throws SQLException {
        try(Connection connection = DriverManager.getConnection(url, user, password);){
            connection.setAutoCommit(false);
            try {
                long id = insertWorkoutWithExercises(workout, connection);
                connection.commit();
                return id;
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public boolean deleteById(long id) throws SQLException {
        String sql = "DELETE FROM workouts WHERE id = ?";
        try(Connection connection = DriverManager.getConnection(url, user, password);
            PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            return statement.executeUpdate() == 1;
        }
    }

    private long insertWorkoutWithExercises(Workout workout, Connection connection) throws SQLException {
        long workoutId = insertWorkout(connection, workout);
        for (Exercise exercise : workout.getExercises()){
            long exerciseId = insertExercise(connection, exercise, workoutId);
            for (ExerciseSet set: exercise.getSets()) {
                insertExerciseSet(connection, set, exerciseId);
            }
        }
        return workoutId;
    }

    private long insertWorkout(Connection connection, Workout workout) throws SQLException {
        String sql = "INSERT INTO workouts (workout_date, name) VALUES (?, ?) RETURNING id";
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setObject(1, workout.getWorkoutDate());
            statement.setString(2, workout.getName());
            try (ResultSet rows = statement.executeQuery()) {
                rows.next();
                return rows.getLong("id");
            }
        }
    }

    private long insertExercise(Connection connection, Exercise exercise, long workoutId) throws SQLException {
        String sql = "INSERT INTO exercises (workout_id, name, description) VALUES (?, ?, ?) RETURNING id";
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, workoutId);
            statement.setString(2, exercise.getName());
            statement.setString(3, exercise.getDescription());
            try (ResultSet rows = statement.executeQuery()) {
                rows.next();
                return rows.getLong("id");
            }
        }
    }

    private void insertExerciseSet(Connection connection, ExerciseSet set, long exerciseId) throws SQLException {
        String sql = "INSERT INTO exercise_sets (exercise_id, weight, reps, difficulty, comment) VALUES (?, ?, ?, ?, ?);";
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, exerciseId);
            statement.setDouble(2, set.getWeight());
            statement.setInt(3, set.getReps());
            statement.setInt(4, set.getDifficulty());
            statement.setString(5,set.getComment());
            statement.executeUpdate();
        }

    }

}


