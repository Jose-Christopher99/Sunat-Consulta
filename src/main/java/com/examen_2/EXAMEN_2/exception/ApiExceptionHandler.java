package com.examen_2.EXAMEN_2.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(RucInvalidException.class)
    public Map<String, String> rucInvalido(RucInvalidException exception){
        return Map.of("message", exception.getMessage());
    }

    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    @ExceptionHandler(SunatProviderException.class)
    public Map<String, String> falloProveedor(SunatProviderException exception){
        return Map.of("message", exception.getMessage());
    }
}
