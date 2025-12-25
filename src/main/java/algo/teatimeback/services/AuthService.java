package algo.teatimeback.services;

import algo.teatimeback.dto.AuthRequest;
import algo.teatimeback.dto.AuthResponse;
import algo.teatimeback.dto.RegisterRequest;
import algo.teatimeback.entity.UserTable;
import algo.teatimeback.eums.Roles;
import algo.teatimeback.exceptions.IncorrectLoginOrPassword;
import algo.teatimeback.exceptions.InvalidData;
import algo.teatimeback.exceptions.UserAlreadyExist;
import algo.teatimeback.managers.UserHandler;
import algo.teatimeback.repositories.UserRepository;
import algo.teatimeback.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final UserRepository userRepository;
    private final UserHandler userHandler;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest userInfo) {
        log.info("Регистрация юзера: {}", userInfo);
        if (userRepository.existsByUsername(userInfo.getUsername())) {
            log.error("Такой юзер уже есть.");
            throw new UserAlreadyExist();
        }
        if (userInfo.getUsername().isEmpty() || userInfo.getPassword().isEmpty()) {
            log.error("Побитая дтошка.");
            throw new InvalidData(userInfo.getUsername().isEmpty() ? "username" : "password");
        }
        String originalPassword = userInfo.getPassword();
        String encodedPassword = passwordEncoder.encode(userInfo.getPassword());
        userInfo.setPassword(encodedPassword);
        userHandler.addUser(userInfo);
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userInfo.getUsername(),
                        originalPassword
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String accessToken = jwtUtil.generateToken(authentication);
        UserTable user = userRepository.findByUsername(userInfo.getUsername());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .type("Bearer")
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole() != null ? user.getRole() : Roles.USER)
                .userLevel(user.getUserLevel() != null ? user.getUserLevel() : 1)
                .currentRating(user.getCurrentRating() != null ? user.getCurrentRating() : 0)
                .build();
    }

    public AuthResponse login(AuthRequest userInfo) {
        log.info("Вход юзера: {}", userInfo);

        if (!passwordEncoder.matches(userInfo.getPassword(), userRepository.findPasswordByUsername(userInfo.getUsername()))) {
            log.error("Неверный логин или пароль.");
            throw new IncorrectLoginOrPassword();
        }

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userInfo.getUsername(),
                        userInfo.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String accessToken = jwtUtil.generateToken(authentication);
        UserTable user = userRepository.findByUsername(userInfo.getUsername());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .type("Bearer")
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole() != null ? user.getRole() : Roles.USER)
                .userLevel(user.getUserLevel() != null ? user.getUserLevel() : 1)
                .currentRating(user.getCurrentRating() != null ? user.getCurrentRating() : 0)
                .build();
    }

}
