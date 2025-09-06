package com.example.eCommerce.Authintaction;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserManagement;
import com.example.eCommerce.UserManagment.UserManagementRepository;
import com.example.eCommerce.UserManagment.UserType;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserManagementRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserManagementRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin") == null) {
            UserManagement admin = new UserManagement();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123")); // encode the password!
            admin.setUserType(UserType.ADMIN);
            admin.setMobile("777777777");
            admin.setStatus(eCommerceStatus.OPEN);
            userRepository.save(admin);
            System.out.println("Admin user created!");
        }
    }
}
