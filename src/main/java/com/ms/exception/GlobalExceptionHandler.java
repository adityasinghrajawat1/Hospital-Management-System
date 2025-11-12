package com.ms.exception;

import com.ms.apiResponse.ApiResponse;
import com.ms.constant.Message;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.objenesis.ObjenesisException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(InvalidTypeException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidException(InvalidTypeException e)
    {
        ApiResponse<Object> response = ApiResponse.builder()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .message(e.getMessage())
                .data(Message.FAILED)
                .build();
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFoundException(NotFoundException nfe) {
        ApiResponse<Object> errorResponse = ApiResponse.builder()
                .statusCode(HttpStatus.NOT_FOUND.value())
                .data(Message.FAILED)
                .message(nfe.getMessage())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RequestFailedException.class)
    public ResponseEntity<ApiResponse<Object>> handleRequestFailedException(RequestFailedException rfe) {
        ApiResponse<Object> errorResponse = ApiResponse.builder()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .data(Message.FAILED)
                .message(rfe.getMessage())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AlreadyPresentException.class)
    public ResponseEntity<ApiResponse<Object>> handleAlreadyPresentException(AlreadyPresentException ape) {
        ApiResponse<Object> errorResponse = ApiResponse.builder()
                .statusCode(HttpStatus.CONFLICT.value())
                .data(Message.FAILED)
                .message(ape.getMessage())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleConstraintViolation(DataIntegrityViolationException ex) {
        String message = ex.getMostSpecificCause().getMessage();

        if (message != null) {
            if (message.contains("email")) {
                return buildResponse("Email already exists.");
            } else if (message.contains("contact")) {
                return buildResponse("Contact number already exists.");
            }
        }

        return buildResponse(Message.ALREADY+Message.TAB+Message.PRESENT+Message.DOT);
    }

    private ResponseEntity<ApiResponse<Object>> buildResponse(String msg) {
        ApiResponse<Object> errorResponse = ApiResponse.builder()
                .statusCode(HttpStatus.CONFLICT.value())
                .message(msg)
                .data(Message.FAILED)
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(IOException.class)
    public ResponseEntity<ApiResponse<Object>> handleIOException(IOException e)
    {
        ApiResponse<Object> response = ApiResponse.builder()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .data(Message.FAILED)
                .message(e.getMessage())
                .build();
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleException(Exception e)
    {
        ApiResponse<Object> response = ApiResponse.builder()
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .data(Message.FAILED)
                .message(e.getMessage())
                .build();
        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
