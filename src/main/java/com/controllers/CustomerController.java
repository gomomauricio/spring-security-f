package com.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ss")
public class CustomerController 
{
	private static Logger log = LoggerFactory.getLogger(CustomerController.class);
	
	@GetMapping("/saludo")
	public String saludo()
	{
		log.info("Entra a saludo");
		return "Hola Rest MGM";
	}

}
