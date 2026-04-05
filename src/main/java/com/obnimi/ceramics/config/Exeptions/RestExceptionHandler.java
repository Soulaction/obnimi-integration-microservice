package com.obnimi.ceramics.config.Exeptions;


import com.obnimi.ceramics.config.Exeptions.Error.ApiError;
import com.obnimi.ceramics.config.Exeptions.Error.Violation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.List;

@Slf4j
@ControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(ApiError.class)
    protected ResponseEntity<ApiResponseError> handleException(ApiError e) {
        ApiResponseError apiError = new ApiResponseError(e.getStatus(), e.getMessage(), null);
        return getError(apiError);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponseError> handleNotFoundError() {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ApiResponseError apiError = new ApiResponseError(status, "Данный адрес не найден", null);
        return getError(apiError);
    }

    @ExceptionHandler(Exception.class)
    protected ResponseEntity<ApiResponseError> handleException(Exception e) {
        log.error("Ошибка сервера", e);
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ApiResponseError apiError = new ApiResponseError(status, "Ошибка сервера: " + e.getMessage(), null);
        return getError(apiError);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponseError> onConstraintValidationException(ConstraintViolationException e) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        final List<Violation> violations = e.getConstraintViolations().stream()
                .map(
                        violation -> new Violation(
                                violation.getPropertyPath().toString(),
                                violation.getMessage()
                        )
                ).toList();
        ApiResponseError apiError = new ApiResponseError(status, "Ошибка валидации данных", violations);
        return getError(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseError> onMethodArgumentNotValidException(
            MethodArgumentNotValidException e
    ) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        final List<Violation> violations = e.getBindingResult().getFieldErrors().stream()
                .map(error -> new Violation(error.getField(), error.getDefaultMessage())).toList();
        ApiResponseError apiError = new ApiResponseError(status, "Ошибка валидации данных", violations);
        return getError(apiError);
    }

    private ResponseEntity<ApiResponseError> getError(ApiResponseError apiError) {
        return new ResponseEntity<>(apiError, apiError.getStatusCode());
    }
}