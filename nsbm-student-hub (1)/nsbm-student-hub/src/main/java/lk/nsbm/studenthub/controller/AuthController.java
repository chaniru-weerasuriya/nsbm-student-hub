package lk.nsbm.studenthub.controller;

import lk.nsbm.studenthub.dto.RegisterRequest;
import lk.nsbm.studenthub.entity.AppUser;
import lk.nsbm.studenthub.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public AppUser register(@Valid @RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }
}
