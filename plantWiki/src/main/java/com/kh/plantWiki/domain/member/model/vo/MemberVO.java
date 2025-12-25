package com.kh.plantWiki.domain.member.model.vo;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class MemberVO {
	private Long userNo;
	private String userId;
	private String userPwd;
	private String email;
	private String tel;
	private String profileUrl;
	private String status;
	private String role;
}
