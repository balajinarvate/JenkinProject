package com.bikkadit.rest;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController 
{
	 @Autowired 
	private Environment environment;
   
	  @GetMapping("/welcome")
	  public ResponseEntity<String> welcome()
	 {
		
		  
		   String property = environment.getProperty("server.port");
		   String msg="Welcome to Bikkid It" + "..."+property;
		  
		  
		 return new ResponseEntity<String>(msg, HttpStatus.OK);
		  
		  
	  }
}
