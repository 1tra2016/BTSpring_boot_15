package javaWeb.ss15.service;

import javaWeb.ss15.dto.response.JwtResponse;
import javaWeb.ss15.dto.user.LoginDTO;
import javaWeb.ss15.dto.user.RegisterDTO;
import javaWeb.ss15.dto.user.UserResponse;
import org.springframework.stereotype.Service;

@Service
public interface IAuthService {
    UserResponse register(RegisterDTO req);
    JwtResponse login (LoginDTO req);
}
