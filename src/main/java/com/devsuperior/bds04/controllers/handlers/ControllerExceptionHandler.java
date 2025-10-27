package com.devsuperior.bds04.controllers.handlers;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.devsuperior.bds04.controllers.handlers.errorHandlersDTOs.CustomError;
import com.devsuperior.bds04.controllers.handlers.errorHandlersDTOs.FieldMessage;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;
       
        CustomError err = new CustomError(Instant.now(), status.value(), "an error occured", request.getRequestURI());
        
        List<FieldMessage> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldMessage(error.getField(), error.getDefaultMessage()))
                .collect(Collectors.toList());
        
        err.setErrors(errors);
        return ResponseEntity.status(status).body(err);
    }

}
