package com.solverminds.nova;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	
	@GetMapping("/hi")
	public String getMethodName() {
		return new String("Hello from shalini");
	}
	

}
