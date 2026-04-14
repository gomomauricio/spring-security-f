package com.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class EncoderPass {

	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	    System.out.println(encoder.encode("pedro123")); 
	    // Esto imprimirá algo parecido a: $2a$10$8.UnVuG9HHgU368.tGoR...

	}

}
