package edu.library_management_system.dto.response;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Getter;

@Builder // create an object of any class
@Getter
//This return response object
public class ApiResonposeDto<T> {

	private int status;
	private String message;
	private T data;

	// factory method create object of Api response

	public static <T> ApiResonposeDto<T> success(T data, String message) {

		return ApiResonposeDto.<T>builder().status(HttpStatus.OK.value()).message(message).data(data).build();

	}
	
	public static <T> ApiResonposeDto<T> created(T data, String message) {

		return ApiResonposeDto.<T>builder().status(HttpStatus.CREATED.value()).message(message).data(data).build();

	}
}
//Builder pattern - method chaining