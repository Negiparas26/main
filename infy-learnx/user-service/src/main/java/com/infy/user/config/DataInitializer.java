package com.infy.user.config;

import com.infy.user.entity.Role;
import com.infy.user.entity.User;
import com.infy.user.entity.UserRole;
import com.infy.user.entity.UserStatus;
import com.infy.user.repository.RoleRepository;
import com.infy.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        Role learnerRole = roleRepository.save(Role.builder().roleId(1L).roleName(UserRole.LEARNER).build());
        Role instructorRole = roleRepository.save(Role.builder().roleId(2L).roleName(UserRole.INSTRUCTOR).build());
        Role adminRole = roleRepository.save(Role.builder().roleId(3L).roleName(UserRole.ADMIN).build());

        userRepository.save(User.builder()
                .userId(101L)
                .firstName("John")
                .lastName("Smith")
                .email("john@test.com")
                .role(learnerRole)
                .status(UserStatus.ACTIVE)
                .createdDate(LocalDate.of(2026, 1, 1))
                .build());

        userRepository.save(User.builder()
                .userId(102L)
                .firstName("Bob")
                .lastName("Jones")
                .email("bob@test.com")
                .role(learnerRole)
                .status(UserStatus.INACTIVE)
                .createdDate(LocalDate.of(2026, 1, 5))
                .build());

        userRepository.save(User.builder()
                .userId(201L)
                .firstName("Alice")
                .lastName("Brown")
                .email("alice@test.com")
                .role(instructorRole)
                .status(UserStatus.ACTIVE)
                .createdDate(LocalDate.of(2026, 1, 10))
                .build());

        userRepository.save(User.builder()
                .userId(301L)
                .firstName("Admin")
                .lastName("User")
                .email("admin@test.com")
                .role(adminRole)
                .status(UserStatus.ACTIVE)
                .createdDate(LocalDate.of(2026, 1, 1))
                .build());
    }
}
