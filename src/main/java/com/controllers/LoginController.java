package com.controllers;

 

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtos.LoginRequest;
import com.security.JwtUtils;
 

@RestController
@RequestMapping("/access")
public class LoginController 
{
	 private static Logger log = LoggerFactory.getLogger(LoginController.class);
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
    private UserDetailsService userDetailsService;
	
	@Autowired
    private JwtUtils jwtUtils;
	
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) 
	{
		// El manager utiliza internamente tu UserDetailsService y BCrypt
        try {
//        	log.info(" --> " + loginRequest.getEmail() + " --> " + loginRequest.getPassword() );
        	
        	// 1. Autenticar las credenciales
        	Authentication auth = authManager.authenticate( 
        			new UsernamePasswordAuthenticationToken(
        					loginRequest.getEmail(), 
                            loginRequest.getPassword() 
        			)
        			);
        	
        	// Generamos AMBOS tokens
        	// 2. Si es exitoso, cargar el usuario y generar token
            final UserDetails userDetails = userDetailsService.loadUserByUsername(auth.getName());
            final String jwt = jwtUtils.generateToken(userDetails);
            final String refreshToken = jwtUtils.generateRefreshToken(userDetails);

            // 3. Devolver el token en un mapa o DTO
            Map<String, String> response = new HashMap<>();
            response.put("token", jwt);
            response.put("refreshToken", refreshToken);
            return ResponseEntity.ok(response);
        	
        	 

        } catch ( AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
        }
	}
	
	
	
	
	@PostMapping("/refresh-token")
	public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> request) 
{
	String refreshToken = request.get("refreshToken");
	
	if( refreshToken != null )
	{
		try {
		String username = jwtUtils.extractUsername(refreshToken);
		UserDetails userDetails = userDetailsService.loadUserByUsername(username);
		
		if(jwtUtils.isTokenValid(refreshToken, userDetails))
		{
			// Generamos un nuevo Access Token (el refresh sigue siendo el mismo o puedes rotarlo)
			String newAccessToken = jwtUtils.generateToken(userDetails);
			
			Map<String, String> response = new HashMap<>();
            response.put("accessToken", newAccessToken);
            response.put("refreshToken", refreshToken); // Opcional: rotar también el refresh
            
            return ResponseEntity.ok(response);
		}
		} catch (Exception e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Refresh Token inválido o expirado");
        }
    }
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Token requerido");
		
		
		
	}
	
	
	
}
	
	
	
	
	
	
	
 
