package com.example.eCommerce.UserManagment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.CachingUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserManagementUserDetailsService implements UserDetailsService{
	@Autowired
	UserManagementRepository userManagementRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    	UserManagement user = userManagementRepository.findByUsername(username);
        return new UserManagementUserDetails(user);
    }

}
