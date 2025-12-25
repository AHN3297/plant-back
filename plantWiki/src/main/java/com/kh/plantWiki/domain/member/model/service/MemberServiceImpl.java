package com.kh.plantWiki.domain.member.model.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kh.plantWiki.domain.member.model.dao.MemberMapper;
import com.kh.plantWiki.domain.member.model.dto.MemberDTO;
import com.kh.plantWiki.domain.member.model.vo.MemberVO;
import com.kh.plantWiki.global.exception.MemberSignUpException;
import com.kh.plantWiki.global.file.service.FileService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
	
	private final MemberMapper memberMapper;
	private final FileService fileService;
	
	
	
	// 회원가입할때 프로필 있으면 있는걸로 없으면 없는걸로 넣어주는 메소드
	private MemberVO generateMemberVO (MemberDTO members, MultipartFile profile) {
		
		MemberVO mv = null;
		
		if(profile != null && !profile.isEmpty()) {
			String filePath = fileService.store(profile);
			
			return MemberVO.builder()
					 .userId(members.getUserId())
					 .userPwd(members.getUserPwd())
					 .email(members.getEmail())
					 .tel(members.getTel())
					 .profileUrl(filePath)
					 .role("ROLE_USER")
					 .build();
		} else {
			return MemberVO.builder()
					 .userId(members.getUserId())
					 .userPwd(members.getUserPwd())
					 .email(members.getEmail())
					 .tel(members.getTel())
					 .role("ROLE_USER")
					 .build();
		}

	}
	
	@Override // 회원가입
	public void signUp(MemberDTO members, MultipartFile profile) {
		
		MemberVO mv = generateMemberVO(members, profile); 
		
		int result = memberMapper.signUp(mv);
		
		if(result <= 0) {
			throw new MemberSignUpException("회원가입에 실패하셨습니다!");
		}
	}
	
	
}
