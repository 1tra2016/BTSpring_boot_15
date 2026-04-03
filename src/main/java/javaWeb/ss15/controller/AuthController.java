package javaWeb.ss15.controller;

import jakarta.validation.Valid;
import javaWeb.ss15.dto.response.ApiResponse;
import javaWeb.ss15.dto.response.JwtResponse;
import javaWeb.ss15.dto.user.LoginDTO;
import javaWeb.ss15.dto.user.RegisterDTO;
import javaWeb.ss15.dto.user.UserResponse;
import javaWeb.ss15.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@RequestBody @Valid RegisterDTO dto) {
        return ResponseEntity.ok(ApiResponse.success(201,
                authService.register(dto),
                "Đăng ký thành công"
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponse>> login(@RequestBody LoginDTO dto) {
        return ResponseEntity.ok(ApiResponse.success(200,
                authService.login(dto)
        ));
    }
}
