package com.project.fitness.Security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.project.fitness.exception.UserNotFoundException;
import com.project.fitness.model.Users;
import com.project.fitness.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService  implements UserDetailsService {

    private final UserRepository userRepository;

    @Override 
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

      
        Users user = userRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new UserNotFoundException("Invalid Credentials"));            

       return User.builder()
        .username(user.getEmail())
        .password(user.getPassword())
        .roles(user.getRole().name())
        .build();
    }
}
