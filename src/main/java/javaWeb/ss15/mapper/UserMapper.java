package javaWeb.ss15.mapper;

import org.mapstruct.Mapper;
import javaWeb.ss15.dto.user.UserResponse;
import javaWeb.ss15.entity.User;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponseDTO(User user);
}