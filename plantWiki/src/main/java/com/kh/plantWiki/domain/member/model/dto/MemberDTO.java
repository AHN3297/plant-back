package com.kh.plantWiki.domain.member.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MemberDTO {
	private Long userNo;
	private String userId;
	private String userPwd;
	private String email;
	private String tel;
	private String profileUrl;
	private String status;
	private String role;
}
