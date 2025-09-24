package com.example.taskmanager.service;

import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetails.*;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.taskmanager.repository.UserRepository;



@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	 private final UserRepository userRepository;
	    public CustomUserDetailsService(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }

	    @Override
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	        com.example.taskmanager.model.User user = userRepository.findByUsername(username)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
	        var authorities = user.getRoles().stream()
	                .map(r -> new SimpleGrantedAuthority(r.name()))
	                .collect(Collectors.toList());
	        return new org.springframework.security.core.userdetails.User(
	                user.getUsername(), user.getPassword(), authorities);
	    }
}
