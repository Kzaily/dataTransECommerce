package com.example.eCommerce.Authintaction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class AuthintactionSecurityConfig {
	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf().disable() // 🔴 disables CSRF (safe for stateless REST APIs)
	            .authorizeHttpRequests()
	            .anyRequest().authenticated()
	            .and()
	            .httpBasic(); // keep basic auth for now
	        return http.build();
	    }
}
