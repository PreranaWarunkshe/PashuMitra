package com.pashumitra.security;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
        import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        UserEntity user = userRepository.findByEmail(username)
                .orElseGet(() ->
                        userRepository.findByMobile(username)
                                .orElseThrow(() ->
                                        new UsernameNotFoundException("User not found"))
                );

        GrantedAuthority authority =
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name());

        return new User(

                user.getEmail(),
                user.getPassword(),
                Collections.singletonList(authority)
        );
    }
}