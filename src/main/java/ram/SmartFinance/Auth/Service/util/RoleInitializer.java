package ram.SmartFinance.Auth.Service.util;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ram.SmartFinance.Auth.Service.common.AuthConstants;
import ram.SmartFinance.Auth.Service.entity.Role;
import ram.SmartFinance.Auth.Service.repository.RoleRepository;

@Component
@RequiredArgsConstructor
public class RoleInitializer {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void init() {

        if (roleRepository.findByName(
                AuthConstants.ROLE_USER
        ).isEmpty()) {

            roleRepository.save(
                    Role.builder()
                            .name(AuthConstants.ROLE_USER)
                            .build()
            );
        }

        if (roleRepository.findByName(
                AuthConstants.ROLE_ADMIN
        ).isEmpty()) {

            roleRepository.save(
                    Role.builder()
                            .name(AuthConstants.ROLE_ADMIN)
                            .build()
            );
        }
    }
}
