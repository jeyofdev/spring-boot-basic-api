package com.tp_bank_ynpv.demo.infrastructure.driving.rest;

import com.tp_bank_ynpv.demo.domain.exception.AccountAlreadyExistsException;
import com.tp_bank_ynpv.demo.domain.exception.AccountNotFoundException;
import com.tp_bank_ynpv.demo.domain.exception.ClientAlreadyExistsException;
import com.tp_bank_ynpv.demo.domain.exception.ClientNotFoundException;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.error.ValidationErrorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorDTO> handleValidationErrors(
            MethodArgumentNotValidException ex
    ) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + " : " + error.getDefaultMessage())
                .findFirst()
                .orElse("Erreur de validation");

        return buildResponse(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ValidationErrorDTO> handleDemoNotFound(
            ClientNotFoundException ex
    ) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ClientAlreadyExistsException.class)
    public ResponseEntity<ValidationErrorDTO> handleDemoExists(
            ClientAlreadyExistsException ex
    ) {
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(AccountAlreadyExistsException.class)
    public ResponseEntity<ValidationErrorDTO> handleDemoExists(
            AccountAlreadyExistsException ex
    ) {
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ValidationErrorDTO> handleGenericError(
            Exception ex
    ) {
        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Une erreur interne est survenue"
        );
    }

    private ResponseEntity<ValidationErrorDTO> buildResponse(
            HttpStatus status,
            String message
    ) {
        ValidationErrorDTO response = new ValidationErrorDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ValidationErrorDTO> handleInvalidJson(
            HttpMessageNotReadableException ex
    ) {
        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Le format JSON envoyé est invalide"
        );
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ModelAndView handleNotFound(NoResourceFoundException exception) {

        ModelAndView modelAndView = new ModelAndView("error/404");

        modelAndView.setStatus(HttpStatus.NOT_FOUND);

        return modelAndView;
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ValidationErrorDTO> handleResponseStatus(
            ResponseStatusException ex
    ) {
        HttpStatus status = HttpStatus.valueOf(
                ex.getStatusCode().value()
        );

        return buildResponse(status, ex.getReason());
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ValidationErrorDTO> handleMethodNotAllowed(
            HttpRequestMethodNotSupportedException ex
    ) {
        return buildResponse(
                HttpStatus.METHOD_NOT_ALLOWED,
                "Méthode HTTP non autorisée pour cette URL"
        );
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ValidationErrorDTO> handleAccountNotFound(
            AccountNotFoundException ex
    ) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }
}