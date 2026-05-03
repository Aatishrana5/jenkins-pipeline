package com.example.jenkins_pipeline;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JController {

	@RequestMapping("/hello")
	public String hello() {
		return "Hello World!";
	}
}
