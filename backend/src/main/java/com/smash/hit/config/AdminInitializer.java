package com.smash.hit.config;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.smash.hit.entity.Role;
import com.smash.hit.entity.User;
import com.smash.hit.repository.UserRepository;

@Component
@ConditionalOnProperty(
    name = "app.admin.enabled",
    havingValue = "true"
)
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.full-name}")
    private String fullName;

    @Value("${app.admin.email}")
    private String email;

    @Value("${app.admin.phone-number}")
    private String phoneNumber;

    @Value("${app.admin.password}")
    private String password;

    public AdminInitializer(UserRepository userRepository,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (userRepository.existsByRole(Role.ADMIN)) {
            return;
        }

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

        if (fullName.trim().length() < 2 ||
            fullName.trim().length() > 100 ||
            !normalizedEmail.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$") ||
            !phoneNumber.matches("\\d{10}") ||
            password.length() < 12 ||
            password.getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new IllegalStateException(
                "Invalid initial admin configuration"
            );
        }

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalStateException(
                "Admin email is already registered"
            );
        }

        User admin = new User();

        admin.setFullName(fullName.trim());
        admin.setEmail(normalizedEmail);
        admin.setPhoneNumber(phoneNumber);
        admin.setPassword(passwordEncoder.encode(password));
        admin.setRole(Role.ADMIN);
        admin.setActive(true);

        userRepository.save(admin);
    }
}