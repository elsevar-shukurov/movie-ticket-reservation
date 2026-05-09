package com.example.movietickerreservation.mapper;

import com.example.movietickerreservation.dto.UserRequestDto;
import com.example.movietickerreservation.dto.UserResponseDto;
import com.example.movietickerreservation.dao.entity.User;

import java.time.LocalDateTime;

public class UserMapper {

    public static User toEntity(UserRequestDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setRole(dto.getRole());
        user.setCreatedAt(LocalDateTime.now());
        user.setActive(true);

        return user;
    }
    public static UserResponseDto toDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setName(user.getName());
        dto.setRole(user.getRole());
        dto.setId(user.getId());
        dto.setActive(user.getActive());

        return dto;
    }
}
