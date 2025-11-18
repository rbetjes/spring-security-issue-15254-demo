package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

	@GetMapping("/test")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity < String >  getTest() {
		return new ResponseEntity < String > ("TEST", HttpStatus.OK);
	}

}
