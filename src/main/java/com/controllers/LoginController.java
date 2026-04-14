package com.controllers;

 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtos.LoginRequest;

@RestController
@RequestMapping("/access")
public class LoginController 
{
	
	@Autowired
	private AuthenticationManager authManager;
	
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) 
	{
		// El manager utiliza internamente tu UserDetailsService y BCrypt
        try {
        	
        	Authentication auth = authManager.authenticate( 
        			new UsernamePasswordAuthenticationToken(
        					loginRequest.getEmail(), 
                            loginRequest.getPassword() 
        			)
        			);
        	
        	// Si la autenticación es exitosa, se guarda en el contexto de seguridad
            SecurityContextHolder.getContext().setAuthentication(auth);
            
            return ResponseEntity.ok("Usuario autenticado con éxito");

        } catch ( AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
        }
	}

}
