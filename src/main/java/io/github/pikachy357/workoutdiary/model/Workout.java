package io.github.pikachy357.workoutdiary.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Workout implements Describable {

    private final LocalDate workoutDate;
    private final String name;
    private final List<Exercise> exercises;
    private final Long id;

    public Workout(LocalDate workoutDate, String name, List<Exercise> exercises) {
        this(null, workoutDate, name, exercises);
    }

    public Workout(Long id, LocalDate workoutDate, String name, List<Exercise> exercises) {
        if (workoutDate == null) {
            throw new IllegalArgumentException("Дата не может быть null");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя null или пустое");
        }
        if (exercises == null) {
            throw new IllegalArgumentException("Список упражнения не может быть null");
        }
        this.id = id;
        this.workoutDate = workoutDate;
        this.name = name;
        this.exercises = new ArrayList<>(exercises);
    }

    public Long getId(){
        return id;
    }

    public LocalDate getWorkoutDate() {
        return workoutDate;
    }

    public String getName() {
        return name;
    }

    public List<Exercise> getExercises() {
        return List.copyOf(exercises);
    }

    public void addExercise(Exercise exercise) {
        if (exercise == null) {
            throw new IllegalArgumentException("Нельзя добавить null упражнение");
        }
        exercises.add(exercise);
    }

    public double getTotalVolume() {
        return exercises.stream().mapToDouble(e -> e.getTotalVolume()).sum();
    }

    public String getStatistics() {
        StringBuilder sb = new StringBuilder();
        sb.append("Кол-во упражнений: ").append(exercises.size()).append("\n");
        sb.append("Общий тоннаж за тренировку: ").append(getTotalVolume()).append("\n\n");
        int number = 1;
        for (Exercise e : exercises) {
            sb.append(number++).append(") ").append(e.getStatistics());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Дата: ").append(workoutDate).append("\n");
        sb.append("Название: ").append(name).append("\n");
        sb.append("Упражнения:").append("\n");
        int number = 1;
        for (Exercise exercise : exercises) {
            sb.append(" ").append(number).append(") ").append(exercise).append("\n\n");
            number++;
        }
        return sb.toString();
    }

    @Override
    public String describe() {
        return "Тренировка: " + name + " Дата: " + workoutDate + " x" + exercises.size() + " упражнений";
    }
}
