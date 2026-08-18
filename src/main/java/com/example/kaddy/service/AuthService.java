package com.example.kaddy.service;

import com.example.kaddy.dto.LoginDto;
import com.example.kaddy.dto.RegisterDto;

public interface AuthService {

    String login(LoginDto loginDto);

    String register(RegisterDto registerDto);


}
