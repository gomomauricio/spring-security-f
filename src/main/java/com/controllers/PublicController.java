package com.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController 
{
	
	private static Logger log = LoggerFactory.getLogger(PublicController.class);
	
	@GetMapping("/version")
	public String saludo()
	{
		log.info("Entra a public/version ");
		return "V.1.2.3";
	}

}
