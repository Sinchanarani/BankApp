package com.ofss.security;

import com.ofss.model.OfssUser;
import com.ofss.model.OfssUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private OfssUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        OfssUser ofssUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        return new User(
                ofssUser.getUsername(),
                ofssUser.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + ofssUser.getRoles().toUpperCase()))
        );
    }
}
