package ram.SmartFinance.Auth.Service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ram.SmartFinance.Auth.Service.common.AuthConstants;
import ram.SmartFinance.Auth.Service.dto.*;
import ram.SmartFinance.Auth.Service.entity.Role;
import ram.SmartFinance.Auth.Service.entity.User;
import ram.SmartFinance.Auth.Service.exception.InvalidCredentialsException;
import ram.SmartFinance.Auth.Service.exception.InvalidTokenException;
import ram.SmartFinance.Auth.Service.exception.UserAlreadyExistsException;
import ram.SmartFinance.Auth.Service.mapper.UserMapper;
import ram.SmartFinance.Auth.Service.redis.RefreshTokenService;
import ram.SmartFinance.Auth.Service.repository.RoleRepository;
import ram.SmartFinance.Auth.Service.repository.UserRepository;
import ram.SmartFinance.Auth.Service.security.JwtUtil;
import ram.SmartFinance.Auth.Service.service.AuthService;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;

    @Override
    public UserResponse register(RegisterRequest request) {

        if (userRepository.existByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException(
                    "Email already registered"
            );
        }

        Role role = roleRepository
                .findByName(AuthConstants.ROLE_USER)
                .orElseThrow();

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .enabled(true)
                .roles(Set.of(role))
                .build();

        userRepository.save(user);

        return UserMapper.toResponse(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(
                        request.getEmail()
                )
                .orElseThrow(
                        () -> new InvalidCredentialsException(
                                "Invalid credentials"
                        )
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {

            throw new InvalidCredentialsException(
                    "Invalid credentials"
            );
        }

        String accessToken =
                jwtUtil.generateAccessToken(
                        user.getEmail()
                );

        String refreshToken =
                jwtUtil.generateRefreshToken(
                        user.getEmail()
                );

        refreshTokenService.saveRefreshToken(
                user.getId(),
                refreshToken
        );

        return LoginResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    @Override
    public TokenResponse refreshToken(
            RefreshTokenRequest request) {

        if (!jwtUtil.isValid(
                request.getRefreshToken()
        )) {

            throw new InvalidTokenException(
                    "Invalid refresh token"
            );
        }

        String username =
                jwtUtil.extractUsername(
                        request.getRefreshToken()
                );

        String accessToken =
                jwtUtil.generateAccessToken(
                        username
                );

        String refreshToken =
                jwtUtil.generateRefreshToken(
                        username
                );

        return TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    @Override
    public void logout(String refreshToken) {

        String email =
                jwtUtil.extractUsername(refreshToken);

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        refreshTokenService.deleteRefreshToken(
                user.getId()
        );
    }
}
