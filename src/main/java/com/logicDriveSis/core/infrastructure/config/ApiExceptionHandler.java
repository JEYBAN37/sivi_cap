package com.logicDriveSis.core.infrastructure.config;


import com.logicDriveSis.core.application.dto.ErrorDetail;
import com.logicDriveSis.core.application.dto.ErrorResponse;
import com.logicDriveSis.core.domain.exception.ApplicationException;
import com.logicDriveSis.core.domain.exception.TechnicalException;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.stream.Collectors;


@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ApiExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleResponseStatusException(ResponseStatusException exception) {
        ErrorDetail errorDetail = toErrorDetail(TechnicalException.Type.ERROR_EXCEPCION_RESPUESTA_ESTADO.build());
        errorDetail = errorDetail.toBuilder()
                .detail(exception.getMessage())
                .build();

        ErrorResponse errorResponse = ErrorResponse.builder()
                .errors(Collections.singletonList(errorDetail))
                .build();

        return new ResponseEntity<>(errorResponse, exception.getStatusCode());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorDetail errorDetail = toErrorDetail(TechnicalException.Type.ERROR_EXCEPCION_GENERICA.build());
        errorDetail = errorDetail.toBuilder()
                .detail(ex.getMessage())
                .build();

        ErrorResponse errorResponse = ErrorResponse.builder()
                .errors(Collections.singletonList(errorDetail))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ApplicationException.class)
    public final ResponseEntity<ErrorResponse> handleBusinessExceptions(ApplicationException exception) {
        ErrorDetail errorDetail = toErrorDetail(exception);

        ErrorResponse errorResponse = ErrorResponse.builder()
                .errors(Collections.singletonList(errorDetail))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgument(IllegalArgumentException exception) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .errors(Collections.singletonList(ErrorDetail.builder()
                        .id("INVALID_ARGUMENT")
                        .type("IllegalArgumentException")
                        .message("Argumento inválido")
                        .detail(exception.getMessage())
                        .build()))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {

        // Convertimos cada campo que falló en un mensaje legible
        String detalles = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorDetail errorDetail = ErrorDetail.builder()
                .id("VALIDATION_ERROR")
                .type("VALIDATION")
                .message("Los datos enviados no cumplen con las reglas de validación.")
                .detail(detalles)
                .build();

        ErrorResponse errorResponse = ErrorResponse.builder()
                .errors(Collections.singletonList(errorDetail))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleMessageNotReadable(HttpMessageNotReadableException ex) {
        ErrorDetail errorDetail = ErrorDetail.builder()
                .id("BAD_REQUEST")
                .type("VALIDATION")
                .message("Formato de JSON inválido o datos mal formados.")
                .detail(ex.getMessage())
                .build();

        return new ResponseEntity<>(ErrorResponse.builder().errors(Collections.singletonList(errorDetail)).build(), HttpStatus.BAD_REQUEST);
    }

    // 2. Captura violaciones de validación a nivel de parámetros de URL o @Validated
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex) {
        ErrorDetail errorDetail = ErrorDetail.builder()
                .id("CONSTRAINT_VIOLATION")
                .type("VALIDATION")
                .message("Violación de restricciones en los datos.")
                .detail(ex.getMessage())
                .build();

        return new ResponseEntity<>(ErrorResponse.builder().errors(Collections.singletonList(errorDetail)).build(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorResponse> handleHandlerMethodValidationException(HandlerMethodValidationException ex) {

        // Extraemos los detalles de los errores de validación
        String detalles = ex.getAllErrors().stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorDetail errorDetail = ErrorDetail.builder()
                .id("VALIDATION_ERROR")
                .type("VALIDATION")
                .message("Los datos enviados no cumplen con las reglas de validación.")
                .detail(detalles)
                .build();

        ErrorResponse errorResponse = ErrorResponse.builder()
                .errors(Collections.singletonList(errorDetail))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    private ErrorDetail toErrorDetail(ApplicationException exception) {
        // Si la excepción tiene una causa (el error real), la usamos para el detalle
        String technicalDetail = (exception.getCause() != null)
                ? exception.getCause().getMessage()
                : exception.getDetail();

        return ErrorDetail.builder()
                .id(exception.getId())
                .type(exception.getErrorType().name())
                .message(exception.getMessage()) // "Error al guardar"
                .detail(technicalDetail)         // "Schema 'COMPANIES' not found"
                .build();
    }
}
