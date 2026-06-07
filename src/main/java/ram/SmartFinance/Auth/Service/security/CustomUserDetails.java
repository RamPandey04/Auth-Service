package ram.SmartFinance.Auth.Service.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import ram.SmartFinance.Auth.Service.entity.Role;
import ram.SmartFinance.Auth.Service.entity.User;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

public class CustomUserDetails extends org.springframework.security.core.userdetails.User {

    private final Long id;

    public CustomUserDetails(User user) {

        super(
                user.getEmail(),
                user.getPassword(),
                mapAuthorities(user.getRoles())
        );

        this.id = user.getId();
    }

    public Long getId() {
        return id;
    }

    private static Collection<? extends GrantedAuthority> mapAuthorities(Set<Role> roles) {

        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .collect(Collectors.toSet());
    }
}
