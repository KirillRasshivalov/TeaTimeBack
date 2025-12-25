package algo.teatimeback.controllers;

import algo.teatimeback.dto.AuthRequest;
import algo.teatimeback.dto.AuthResponse;
import algo.teatimeback.dto.RegisterRequest;
import algo.teatimeback.services.AuthService;
import algo.teatimeback.services.UserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class RegisterController {

    private static final Logger log = LoggerFactory.getLogger(RegisterController.class);

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registerUser(@RequestBody RegisterRequest request) {
        log.info("Запрос на регистрацию: {}", request);
        AuthResponse authResponse = authService.register(request);
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(@RequestBody AuthRequest request) {
        log.info("Запрос на вход от пользователя: {}", request.getUsername());
        AuthResponse authResponse = authService.login(request);
        return ResponseEntity.ok(authResponse);

    }
}
