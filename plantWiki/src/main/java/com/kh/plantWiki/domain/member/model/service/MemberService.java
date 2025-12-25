package com.kh.plantWiki.domain.member.model.service;

import org.springframework.web.multipart.MultipartFile;

import com.kh.plantWiki.domain.member.model.dto.MemberDTO;

public interface MemberService {

	void signUp(MemberDTO members, MultipartFile profile);

}
