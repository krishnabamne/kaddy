package com.example.kaddy.serviceimpl;

import com.example.kaddy.dto.LoginDto;
import com.example.kaddy.dto.RegisterDto;
import com.example.kaddy.entity.Role;
import com.example.kaddy.entity.User;
import com.example.kaddy.exception.DuplicateAccountException;
import com.example.kaddy.repository.RoleRepository;
import com.example.kaddy.repository.UserRepository;
import com.example.kaddy.security.JwtTokenProvider;
import com.example.kaddy.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthserviceImpl implements AuthService {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String login(LoginDto loginDto) {

       Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDto
                .getUsernameOrEmail(), loginDto.getPassword()));

       //authentication returns securitycontextholder object
        SecurityContextHolder.getContext().setAuthentication(authentication);

        //generate token for the authenticated user and return it to the client using jwtTokenProvider
        String token = jwtTokenProvider.generateToken(authentication);

        return token;
    }

    @Override
    public String register(RegisterDto registerDto) {

        //check if user exists by username in the database
        if (userRepository.existsByUsername(registerDto.getUsername())){
            throw new DuplicateAccountException("Username already exists" + registerDto.getUsername());
        }

        //check if user exists by email in the database
        if (userRepository.existsByEmail(registerDto.getEmail())){
            throw new DuplicateAccountException("Email already exists" + registerDto.getEmail());
        }

        User user = new User();
        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName("ROLE_USER").get();
        roles.add(userRole);
        user.setRoles(roles);

        userRepository.save(user);

        return "User registered successfully";
    }
}
