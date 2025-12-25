package com.kh.plantWiki.global.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.plantWiki.global.common.ApiResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalHandlerException {

	/* 공통 응답 포맷 */
	private ResponseEntity<ApiResponse<Object>> createErrorResponseEntity(Exception e, HttpStatus status) {
		return ApiResponse.failure(e.getMessage(), status);
	}
	// 잘못된 상태 전달시
	@ExceptionHandler(IllegalStateException.class)
	public ResponseEntity<ApiResponse<Object>> handleIllegalArgumentException(IllegalStateException e) {
		return createErrorResponseEntity(e, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(MemberSignUpException.class)
	public ResponseEntity<ApiResponse<Object>> handleMemberSignUpException(MemberSignUpException e) {
		return createErrorResponseEntity(e, HttpStatus.BAD_REQUEST);
	}
}
