package edu.library_management_system.entity.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GloabalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResoponseDto> handleNotFoundException(ResourceNotFoundException ex, HttpServletRequest req){
		 
		ErrorResoponseDto dto = ErrorResoponseDto.builder()
				.statusCode(HttpStatus.NOT_FOUND.compareTo())
				.message(ex.getMessage())
				.error("NOT_FOUND")
				.timeStamp(LocalDateTime.now())
				.path(req.getRequestURI)
				.build();	
		return ResponseEntity.status(HttpStatus.NOTFOUND).dto;
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
