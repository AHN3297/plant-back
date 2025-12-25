package com.kh.plantWiki.global.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse<T> {
	
	private boolean success;
	private String message;
	private Object data;
	
	// 
	private ApiResponse(boolean success, String message, Object data ) {
		this.success = success;
		this.message = message;
		this.data = data;
		
	}
	
	// 성공 응답
	public static <T> ResponseEntity<ApiResponse<T>> ok(Object data) {
		return ResponseEntity.ok(new ApiResponse<T>(true , "요청 성공 ", data));
	}
	
	public static <T> ResponseEntity<ApiResponse<T>> ok(Object data, String message) {
		return ResponseEntity.ok(new ApiResponse<T>(true, message, data));
	}
	
	public static <T> ResponseEntity<ApiResponse<T>> created(Object data) {
		return ResponseEntity.status(HttpStatus.CREATED)
							 .body(new ApiResponse<T>(true, "생성 완료", data));
	}
	
	public static <T> ResponseEntity<ApiResponse<T>> created(String message) {
		return ResponseEntity.status(HttpStatus.CREATED)
							 .body(new ApiResponse<T>(true,"생성 완료", message));
	}
	
	// 실패 응답
	public static <T> ResponseEntity<ApiResponse<T>> failure(String message, HttpStatus status) {
		return ResponseEntity.status(status).body(new ApiResponse<T>(false , message , null));
	}
}
