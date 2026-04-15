package edu.library_management_system.entity.exception;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
@Builder
@Getter
//Relation with exception
public class ErrorResoponseDto {
	private int statusCode;
	private String message;
	private String error;
	private String path;
	private LocalDateTime timestamp;

}
