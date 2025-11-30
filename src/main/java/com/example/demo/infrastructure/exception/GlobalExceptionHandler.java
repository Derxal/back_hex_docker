package com.example.demo.infrastructure.exception;

import com.example.demo.infrastructure.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorResponse error = new ErrorResponse(
                "Bad Request",
                ex.getMessage(),
                HttpStatus.BAD_REQUEST.value()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex) {
        // Extraer mensaje más específico si es un error de Docker
        String message = ex.getMessage();

        if (message != null && message.contains("Docker")) {
            if (message.contains("Connect") || message.contains("connect")) {
                message = "No se puede conectar con Docker. Asegúrate de que Docker Desktop está corriendo.";
            } else if (message.contains("already in use") || message.contains("Conflict")) {
                message = "El nombre del contenedor ya está en uso o el puerto está ocupado.";
            } else if (message.contains("not found") || message.contains("No such")) {
                message = "Contenedor no encontrado.";
            } else if (message.contains("image") || message.contains("Image")) {
                message = "Error con la imagen Docker: " + ex.getMessage();
            }
        }

        ErrorResponse error = new ErrorResponse(
                "Internal Server Error",
                message != null ? message : "Error interno del servidor",
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
                "Internal Server Error",
                "Error inesperado: " + ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
