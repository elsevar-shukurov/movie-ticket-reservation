package com.example.movietickerreservation.mapper;

import com.example.movietickerreservation.dto.MovieRequestDto;
import com.example.movietickerreservation.dto.MovieResponseDto;
import com.example.movietickerreservation.dao.entity.Movie;

import java.time.LocalDateTime;

public class MovieMapper {

    public static Movie toEntity(MovieRequestDto dto) {
        Movie movie = new Movie();
        movie.setTitle(dto.getTitle());
        movie.setGenre(dto.getGenre());
        movie.setTotalSeats(dto.getTotalSeats());
        movie.setAvailableSeats(dto.getTotalSeats());
        movie.setCreatedAt(LocalDateTime.now());
        return movie;
    }

    public static MovieResponseDto toDto(Movie movie) {
        MovieResponseDto dto = new MovieResponseDto();
        dto.setId(Math.toIntExact(movie.getId()));
        dto.setTitle(movie.getTitle());
        dto.setGenre(movie.getGenre());
        dto.setAvailableSeats(movie.getAvailableSeats());
        return dto;
    }
}