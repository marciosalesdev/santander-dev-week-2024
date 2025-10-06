package com.marciosalesdev.sdw24.adapters.in;

import com.marciosalesdev.sdw24.domain.exception.ChampionsNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ChampionsNotFoundException.class)
    public ResponseEntity<ApiError> handlerDomainException(ChampionsNotFoundException domainHandler) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError(domainHandler.getMessage()));
    }
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
     @ExceptionHandler(Exception.class)
    public ApiError handlerDomainException(Exception error) {
    return new ApiError("Erro Ops");

    }

    public record ApiError(String message) {}
}
