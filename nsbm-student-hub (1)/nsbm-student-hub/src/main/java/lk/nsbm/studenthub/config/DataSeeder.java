package lk.nsbm.studenthub.config;

import lk.nsbm.studenthub.entity.AppUser;
import lk.nsbm.studenthub.entity.Role;
import lk.nsbm.studenthub.repository.RoleRepository;
import lk.nsbm.studenthub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    @Bean
    public CommandLineRunner seed(PasswordEncoder passwordEncoder) {
        return args -> {
            // Seed roles
            Role roleUser = roleRepository.findByName("ROLE_USER")
                    .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_USER").build()));
            Role roleAdmin = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ADMIN").build()));

            // Seed default admin
            if (!userRepository.existsByUsername("admin")) {
                AppUser admin = AppUser.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin123"))
                        .build();
                admin.getRoles().add(roleAdmin);
                userRepository.save(admin);
            }
        };
    }
}
