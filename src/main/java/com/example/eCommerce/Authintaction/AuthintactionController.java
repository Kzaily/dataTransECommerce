package com.example.eCommerce.Authintaction;

import javax.naming.AuthenticationException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.eCommerce.UserManagment.UserManagementRepository;

@RestController
@RequestMapping("/auth")
public class AuthintactionController {
	  private final AuthenticationManager authManager;
	    private final AuthintactionJwtUtil jwtUtil;
	    private final UserManagementRepository userRepository;

	    public AuthintactionController(AuthenticationManager authManager, AuthintactionJwtUtil jwtUtil, UserManagementRepository userRepository) {
	        this.authManager = authManager;
	        this.jwtUtil = jwtUtil;
	        this.userRepository = userRepository;
	    }

	    @PostMapping("/login")
	    public String login(@RequestBody AuthRequest request) {
	        authManager.authenticate(new UsernamePasswordAuthenticationToken(
			        request.getUsername(), request.getPassword()));
	        return jwtUtil.generateToken(request.getUsername());
	    }
	}

	class AuthRequest {
	    private String username;
	    private String password;
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}

	
}
