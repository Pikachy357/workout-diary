package io.github.pikachy357.workoutdiary.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.exc.InvalidFormatException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationException(
            MethodArgumentNotValidException e
    ) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(),error.getDefaultMessage());
        }

        return errors;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleUnreadableMessage(
            HttpMessageNotReadableException e
    ) {
        if (e.getCause() instanceof InvalidFormatException ex && !ex.getPath().isEmpty()){
            StringBuilder path = new StringBuilder();
            for(JacksonException.Reference reference : ex.getPath()){
                String property = reference.getPropertyName();
                if(property != null){
                    if (!path.isEmpty()){
                        path.append(".");
                    }
                    path.append(property);
                } else if (reference.getIndex() >= 0) {
                    path.append("[")
                        .append(reference.getIndex())
                        .append("]");
                }
            }
            if (!path.isEmpty()){
                return Map.of(path.toString(), "Некорректный формат данных");
            }
        }
        return Map.of("error", "Некорректный формат данных");
    }
}