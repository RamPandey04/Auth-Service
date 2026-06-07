package ram.SmartFinance.Auth.Service.service;

import ram.SmartFinance.Auth.Service.dto.*;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    TokenResponse refreshToken(
            RefreshTokenRequest request
    );

    void logout(String refreshToken);
}
