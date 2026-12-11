package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class BookController {
	
	
	  @GetMapping("/")
	  public String home ()
	  {
		  return "Welcome to Libarary Information System";
	  }
	  @GetMapping("/book")
	  public String Books() {
		  return "JAvA, C++, PYTHON, Odyssey";
		  
	  }
	  @GetMapping("/user")
	  public String user() {
		  return "2510030015,Chanikya CSE";
		  
	  }
	  
}
