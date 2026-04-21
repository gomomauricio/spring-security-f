package com.security;

import io.jsonwebtoken.Claims;
import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils 
{
	//  clave secreta segura (mínimo 32 caracteres)
    private static final String SECRET_KEY = "pruebas_clave_secreta_super_segura_que nadie debe saber";
    private static final long TOKEN_EXPIRATION = 2400000; // 40 minutos 
    private static final long REFRESH_TOKEN_EXPIRATION = 604800000; // 7 días en milisegundos
	

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(UserDetails user) {
    	
    	// Extraemos los roles y los convertimos a una lista de Strings
        List<String> roles = user.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
    	
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("roles", roles) // <-- Agregamos los roles  
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + TOKEN_EXPIRATION))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    
    
    
    /*
     * Necesitamos un método para generar un token que dure mucho más tiempo 
     * (por ejemplo, 7 días) y que quizás no contenga tantos claims (roles) 
     * para que sea más ligero.
     */
    
    public String generateRefreshToken(UserDetails user) {
    	return Jwts.builder()
    			   .setSubject(user.getUsername())
    			   .setIssuedAt(new Date(System.currentTimeMillis()))
                   .setExpiration(new Date(System.currentTimeMillis() + REFRESH_TOKEN_EXPIRATION))
                   .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                   .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claimsResolver.apply(claims);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }
}