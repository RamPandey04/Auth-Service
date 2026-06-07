package ram.SmartFinance.Auth.Service.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final StringRedisTemplate redisTemplate;

    private static final long EXPIRATION = 7;

    @Override
    public void saveRefreshToken(Long userId, String token) {

        redisTemplate.opsForValue()
                .set(
                        "refresh:" + userId,
                        token,
                        EXPIRATION,
                        TimeUnit.DAYS
                );
    }

    @Override
    public String getRefreshToken(Long userId) {

        return redisTemplate.opsForValue()
                .get("refresh:" + userId);
    }

    @Override
    public void deleteRefreshToken(Long userId) {

        redisTemplate.delete("refresh:" + userId);
    }
}
