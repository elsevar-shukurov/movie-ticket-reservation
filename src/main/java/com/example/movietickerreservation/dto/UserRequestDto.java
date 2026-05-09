package com.example.movietickerreservation.dto;


import com.example.movietickerreservation.enums.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {
    private String name;
    private Role role;

}
