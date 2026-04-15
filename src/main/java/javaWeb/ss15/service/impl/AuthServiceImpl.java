package javaWeb.ss15.service.impl;


import javaWeb.ss15.dto.response.JwtResponse;
import javaWeb.ss15.dto.user.LoginDTO;
import javaWeb.ss15.dto.user.RegisterDTO;
import javaWeb.ss15.dto.user.UserResponse;
import javaWeb.ss15.entity.User;
import javaWeb.ss15.entity.enums.Role;
import javaWeb.ss15.exception.exceptions.DuplicateResourceException;
import javaWeb.ss15.exception.exceptions.InvalidPasswordException;
import javaWeb.ss15.exception.exceptions.ResourceNotFoundException;
import javaWeb.ss15.mapper.UserMapper;
import javaWeb.ss15.repository.UserRepository;
import javaWeb.ss15.security.jwt.JwtProvider;
import javaWeb.ss15.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final UserMapper userMapper;

    @Override
    public UserResponse register(RegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) throw new DuplicateResourceException("Email đã tồn tại");
        if (userRepository.existsByPhone(dto.getPhone())) throw new DuplicateResourceException("Số điện thoại đã tồn tại");

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_CUSTOMER);

        user = userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

    @Override
    public JwtResponse login(LoginDTO req) {
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) throw new InvalidPasswordException("Sai mật khẩu");
        String accessToken = jwtProvider.generateToken(user.getEmail());
        return new JwtResponse(
                accessToken,
                "Bearer",
                user.getEmail()
        );
    }
}