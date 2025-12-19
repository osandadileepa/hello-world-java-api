package com.osanda.helloworld.controller;

import com.osanda.helloworld.dto.GreetingResponse;
import com.osanda.helloworld.service.GreetingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
public class GreetingController {

	private final GreetingService greetingService;

	@GetMapping("/hello-world")
	public ResponseEntity<GreetingResponse> helloWorld(@RequestParam(value = "name", required = false) String name) {
		log.info("Received request for greeting with name: {}", name);
		GreetingResponse response = greetingService.greet(name);
		return ResponseEntity.ok(response);
	}
}
