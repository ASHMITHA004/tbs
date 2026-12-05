package com.project.Train_Booking_System.exception;

import javax.naming.AuthenticationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.project.Train_Booking_System.dto.response.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandeller {
	  @ExceptionHandler(RuntimeException.class)
	    public ResponseEntity<ResponseStructure<String>> handleRuntime(
	            RuntimeException ex) {

	        ResponseStructure<String> response =
	                new ResponseStructure<>(
	                        400,
	                        ex.getMessage(),
	                        null
	                );

	        return ResponseEntity.badRequest().body(response);
	    }

	    @ExceptionHandler(AuthenticationException.class)
	    public ResponseEntity<ResponseStructure<String>> handleAuthentication(
	            AuthenticationException ex) {

	        ResponseStructure<String> response =
	                new ResponseStructure<>(
	                        401,
	                        "Invalid email or password",
	                        null
	                );

	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body(response);
	    }

	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ResponseStructure<String>> handleValidation(
	            MethodArgumentNotValidException ex) {

	        String message = ex.getBindingResult()
	                .getFieldErrors()
	                .get(0)
	                .getDefaultMessage();

	        ResponseStructure<String> response =
	                new ResponseStructure<>(
	                        400,
	                        message,
	                        null
	                );

	        return ResponseEntity.badRequest().body(response);
	    }

}
