package com.arpan.aibuildpilot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.arpan.aibuildpilot.service.BuildService;

@RestController
public class BuildController {
	@Autowired
	BuildService bs;
	
	@PostMapping("/generate")
	public String generate(@RequestBody String prompt) {
		return bs.generateApplication(prompt);
	}
	}
