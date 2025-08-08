package com.mercadolibre.msproduct.infrastructure.common.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ApiExceptionHandler {

    private static final String ERROR_VALIDATION = "Error al ingresar datos.";

    @ExceptionHandler(BussinesRuleException.class)
    public ResponseEntity<ApiExceptionResponse> handleBussinesRuleException(BussinesRuleException ex) {
        ApiExceptionResponse response = new ApiExceptionResponse
                (ex.getClass().getSimpleName()
                        , ex.getHttpStatus().getReasonPhrase()
                        , ex.getHttpStatus().toString(),
                        ex.getLocalizedMessage());
        return new ResponseEntity(response, ex.getHttpStatus());
    }

    //
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiExceptionResponse> handleGenericException(Exception ex) {
        log.error("Ha ocurrido un error inesperado: {}", ex.getMessage(), ex);


        ApiExceptionResponse response = new ApiExceptionResponse
                (ex.getClass().getSimpleName()
                        , "Error Interno del Servidor"
                        , ERROR_VALIDATION,
                        ex.getMessage());
        return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}