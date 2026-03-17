package com.quiz.config;

import com.quiz.entity.User;
import com.quiz.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setEmail("admin@quiz.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setName("Admin User");
                admin.setRole(User.Role.ADMIN);
                userRepository.save(admin);

                User instructor = new User();
                instructor.setEmail("instructor@quiz.com");
                instructor.setPassword(passwordEncoder.encode("instructor123"));
                instructor.setName("Instructor User");
                instructor.setRole(User.Role.INSTRUCTOR);
                userRepository.save(instructor);

                User student = new User();
                student.setEmail("student@quiz.com");
                student.setPassword(passwordEncoder.encode("student123"));
                student.setName("Student User");
                student.setRole(User.Role.STUDENT);
                userRepository.save(student);

                System.out.println("Default users created successfully!");
            }
        };
    }
}
