package com.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.entities.User;
import com.repositories.UserRepository;

@Service
public class MyUserDetailService implements UserDetailsService
{
	
	@Autowired
	private UserRepository repository;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		User user = repository.findByEmail(email).orElseThrow( () -> new UsernameNotFoundException("Usuario no encontrado: " + email));
		 
		return org.springframework.security.core.userdetails.User.builder()
				 .username( user.getEmail() )
				 .password( user.getPassword())
				 .roles(user.getRole().replace("ROLE_", "")) // Spring añade el prefijo ROLE_ automáticamente
				 .build();
	}

}
