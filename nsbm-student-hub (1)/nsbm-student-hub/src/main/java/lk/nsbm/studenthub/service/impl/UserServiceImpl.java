package lk.nsbm.studenthub.service.impl;

import lk.nsbm.studenthub.dto.RegisterRequest;
import lk.nsbm.studenthub.entity.AppUser;
import lk.nsbm.studenthub.entity.Role;
import lk.nsbm.studenthub.repository.RoleRepository;
import lk.nsbm.studenthub.repository.UserRepository;
import lk.nsbm.studenthub.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AppUser registerUser(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new IllegalStateException("ROLE_USER not found. Seed data failed."));

        AppUser user = AppUser.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        user.getRoles().add(userRole);

        return userRepository.save(user);
    }
}
