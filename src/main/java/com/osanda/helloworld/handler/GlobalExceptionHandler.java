package com.osanda.helloworld.handler;

import com.osanda.helloworld.dto.ErrorResponse;
import com.osanda.helloworld.exception.InvalidInputException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(InvalidInputException.class)
	public ResponseEntity<ErrorResponse> handleInvalidInput(InvalidInputException ex) {
		log.error("Handling InvalidInputException: {}", ex.getMessage());
		return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
	}
}
