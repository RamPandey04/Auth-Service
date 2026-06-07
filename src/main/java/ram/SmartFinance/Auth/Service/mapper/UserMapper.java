package ram.SmartFinance.Auth.Service.mapper;

import ram.SmartFinance.Auth.Service.dto.UserResponse;
import ram.SmartFinance.Auth.Service.entity.User;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}