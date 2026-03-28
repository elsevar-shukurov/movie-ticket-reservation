package com.example.movietickerreservation.mapper;

import com.example.movietickerreservation.dto.ReservationRequestDto;
import com.example.movietickerreservation.dto.ReservationResponseDto;
import com.example.movietickerreservation.dao.entity.Reservation;
import com.example.movietickerreservation.dao.entity.User;
import com.example.movietickerreservation.dao.entity.Movie;
import com.example.movietickerreservation.enums.ReservationStatus;

import java.time.LocalDateTime;

public class ReservationMapper {

    public static Reservation toEntity(ReservationRequestDto dto) {
        Reservation reservation = new Reservation();
        reservation.setUserId(dto.getUserId());
        reservation.setMovieId(dto.getMovieId());
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setCreatedAt(LocalDateTime.now());
        return reservation;
    }

    public static ReservationResponseDto toDto(Reservation reservation) {
        ReservationResponseDto dto = new ReservationResponseDto();
        dto.setId(reservation.getId());
        dto.setUserId(reservation.getUserId());
        dto.setMovieId(reservation.getMovieId());
        dto.setStatus(reservation.getStatus());
        return dto;
    }
}
