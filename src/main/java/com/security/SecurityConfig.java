package com.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource; 

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	
	@Autowired
    private JwtFilter jwtFilter; // Inyectamos el filtro creado  
	
	// 1. Inyectar la configuración de autenticación de Spring
    @Bean
    public AuthenticationManager authenticationManager( AuthenticationConfiguration authConfig) throws Exception
    {
    	/** El AuthenticationManager se usa principalmente cuando quieres crear un endpoint 
    	 * de login manual (por ejemplo, para devolver un token JWT
    	 *  o manejar sesiones personalizadas).**/
    	return authConfig.getAuthenticationManager();
    }
    
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception
	{
		http.
			csrf( csrf -> csrf.disable() ). //CSRF se deshabilita porque no uso sesiones ni cookies, sino autenticación stateless
			cors( cors -> cors.configurationSource( corsConfig() ) ).
			headers( headers -> headers.frameOptions( frame -> frame.disable() ) ).
		    authorizeHttpRequests( auth -> auth
		    									.requestMatchers("/public/**", "/access/**" ).permitAll()
		    									.requestMatchers("/api/**").authenticated()
		    									.anyRequest().permitAll()
		    					 ).
//		    formLogin(Customizer.withDefaults()). // solo si es pagina web
		    sessionManagement( session -> session.sessionCreationPolicy( SessionCreationPolicy.STATELESS ) ). //stateless session (importante para APIs)
		 // 1. Quitamos httpBasic ya que usaremos Tokens
//		    httpBasic( Customizer.withDefaults());
		    
		 // 2. Registramos el filtro JWT antes del UsernamePasswordAuthenticationFilter
             addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		
		    
		return http.build();
	}
	
	
	
//	@Bean
//	InMemoryUserDetailsManager inmemoUsers()
//	{
//		//usuarios perzonalizados
//		UserDetails admin = User.withUsername("admin")
//				                .password( encoder().encode("adminmgm"))
////				                .authorities("ADMIN")
//				                .roles("ADMIN")
//				                .build();
//		
//		UserDetails user = User.withUsername("mgm@mgm.com")
//				               .password( encoder().encode("test"))
////				               .authorities("USER")
//				               .roles("ADMIN")
//				               .build();
//		
//		
//		return new InMemoryUserDetailsManager(admin,user);
//		
//	}
	
	
	// contraseñas sin encoder
	@Bean
	PasswordEncoder encoder()
	{
//		return NoOpPasswordEncoder.getInstance();
		return new BCryptPasswordEncoder();
	}

	
		@Bean
	    CorsConfigurationSource corsConfig()
	    {
	        var config = new CorsConfiguration();

	        config.setAllowedOrigins(List.of( "http://localhost:8080","http://my-app.com"));
	        //config.setAllowedOrigins(List.of("*")); // deja pasar todos
	        //config.setAllowedMethods(List.of("GET","POST")); //cualquiera que quisieramos
	        config.setAllowedMethods(List.of("*"));
	        config.setAllowedHeaders(List.of("*"));

	        var source = new org.springframework.web.cors.UrlBasedCorsConfigurationSource();

	        source.registerCorsConfiguration("/**",config); //todos los paths protegidos

	        return source;

	    }


	 

}
