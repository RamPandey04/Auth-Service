package ram.SmartFinance.Auth.Service.redis;

public interface RefreshTokenService {

    void saveRefreshToken(Long userId, String token);

    String getRefreshToken(Long userId);

    void deleteRefreshToken(Long userId);
}