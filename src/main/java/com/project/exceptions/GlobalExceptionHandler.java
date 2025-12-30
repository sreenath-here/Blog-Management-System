package com.project.exceptions;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.validation.ConstraintViolationException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
		Map<String, String> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
				.collect(Collectors.toMap(err -> err.getField(), err -> err.getDefaultMessage(), (a, b) -> a // merge
																												// strategy
																												// in
																												// case
																												// of
																												// duplicates
				));

		ApiError err = ApiError.builder().status(HttpStatus.BAD_REQUEST.value()).error("Validation Failed")
				.message("One or more fields have invalid values").details(fieldErrors).timestamp(LocalDateTime.now())
				.build();

		return ResponseEntity.badRequest().body(err);
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiError> handleConstraint(ConstraintViolationException ex) {
		Map<String, String> violations = ex.getConstraintViolations().stream()
				.collect(Collectors.toMap(v -> v.getPropertyPath().toString(), v -> v.getMessage(), (a, b) -> a));

		ApiError err = ApiError.builder().status(HttpStatus.BAD_REQUEST.value()).error("Constraint Violation")
				.message("Invalid request parameters").details(violations).timestamp(LocalDateTime.now()).build();

		return ResponseEntity.badRequest().body(err);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex) {
		ApiError err = ApiError.builder().status(HttpStatus.NOT_FOUND.value()).error("Not Found")
				.message(ex.getMessage()).timestamp(LocalDateTime.now()).build();

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiError> handleDataIntegrity(DataIntegrityViolationException ex) {
		ApiError err = ApiError.builder().status(HttpStatus.CONFLICT.value()).error("Data Integrity Violation")
				.message("Operation violated database constraints").timestamp(LocalDateTime.now()).build();

		return ResponseEntity.status(HttpStatus.CONFLICT).body(err);
	}

//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ApiError> handleGeneric(Exception ex) {
//        ApiError err = ApiError.builder()
//            .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
//            .error("Internal Server Error")
//            .message("An unexpected error occurred")
//            .timestamp(LocalDateTime.now())
//            .build();
//
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
//    }

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGeneric(Exception ex) {
		// Log full stack for debugging
		ex.printStackTrace();

		String root = Optional.ofNullable(ex.getCause()).map(Throwable::getMessage).orElse(ex.getMessage());

		ApiError err = ApiError.builder().status(HttpStatus.INTERNAL_SERVER_ERROR.value())
				.error("Internal Server Error").message(root != null ? root : "An unexpected error occurred")
				.timestamp(LocalDateTime.now()).build();

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
	}

}
