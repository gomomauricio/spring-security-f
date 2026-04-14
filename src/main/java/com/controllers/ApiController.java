package com.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

	private static Logger log =  LoggerFactory.getLogger(ApiController.class);
	
	
	@PostMapping("/saludo")
	public String saludo()
	{
		log.info("Entra a saludo");
		return "Hola Rest MGM";
	}
	
}
