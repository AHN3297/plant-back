package com.kh.plantWiki.domain.member.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kh.plantWiki.domain.member.model.dto.MemberDTO;
import com.kh.plantWiki.domain.member.model.service.MemberService;
import com.kh.plantWiki.global.common.ApiResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

	private final MemberService memberService;
	// 회원가입 
	@PostMapping
	public ResponseEntity<ApiResponse<Object>> signUp(@RequestBody MemberDTO members
													, @RequestPart MultipartFile profile) {
		
		memberService.signUp(members, profile);
		
		return ApiResponse.created(null);
	}
}
