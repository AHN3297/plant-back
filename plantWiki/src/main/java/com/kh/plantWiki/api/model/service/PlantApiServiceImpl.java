package com.kh.plantWiki.api.model.service;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import lombok.RequiredArgsConstructor;

@Controller
@ResponseBody
@RequestMapping("api")
@RequiredArgsConstructor
public class PlantApiServiceImpl implements PlantApiService {
	private final PlantApiService service;
	
	@GetMapping("/plant")
	public String getPlant() throws Exception {
		return null;
	}
	
}
