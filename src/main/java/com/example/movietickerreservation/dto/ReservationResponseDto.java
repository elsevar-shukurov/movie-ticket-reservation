package com.example.movietickerreservation.dto;

import com.example.movietickerreservation.enums.ReservationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {
    private Long id;
    private Long userId;
    private Long movieId;
    private ReservationStatus status;
}
