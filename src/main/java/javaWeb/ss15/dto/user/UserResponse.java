package javaWeb.ss15.dto.user;

import javaWeb.ss15.entity.enums.Role;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String phone;
    private String email;
    private String password;
    private Role role;
}
