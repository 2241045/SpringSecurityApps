package com.hrapp.cts.ssa.services;

import com.hrapp.cts.ssa.entities.UserAccount;
import com.hrapp.cts.ssa.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/*
When we define a UserDetailsService bean,
Spring Boot's default configuration automatically detects it and
"wires" it into the AuthenticationManager */
@Service
public class UserDetailsServiceAndUserAccountServiceImpl implements UserAccountService, UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserDetailsServiceAndUserAccountServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAccount user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getRoles().split(",")) // Loads "ROLE_USER", etc.
                .build();
    }

    @Override
    public UserAccount createUser(UserAccount user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if(user.getRoles()==null) {
            user.setRoles("ROLE_USER"); // Default role
        }
        return userRepository.save(user);
    }
}
