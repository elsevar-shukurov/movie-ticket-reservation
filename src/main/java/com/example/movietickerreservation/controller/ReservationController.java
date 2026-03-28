package com.example.movietickerreservation.controller;

import com.example.movietickerreservation.dto.MovieRequestDto;
import com.example.movietickerreservation.dto.MovieResponseDto;
import com.example.movietickerreservation.dto.ReservationRequestDto;
import com.example.movietickerreservation.dto.UserRequestDto;
import com.example.movietickerreservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/general")
public class ReservationController {
    final ReservationService reservationService;

    @PostMapping("/user/create")
    public void createUser(@RequestBody UserRequestDto  userRequestDto) {
        reservationService.createUser(userRequestDto);
    }
    @PatchMapping("/user/change-status/{id}")
    public void changeStatus(@PathVariable Long id){
        reservationService.changeStatus(id);
    }

    @PostMapping("/movie/create")
    public void  createMovie(@RequestBody MovieRequestDto movieRequestDto){
        reservationService.createMovie(movieRequestDto);
    }

    @GetMapping("/movie/all")
    public List<MovieResponseDto> getAllMovies(){
        return reservationService.getAllMovies();
    }
    @PostMapping("/reservation/create")
    public void createReservation(@RequestBody ReservationRequestDto reservationRequestDto){
        reservationService.createReservation(reservationRequestDto);
    }

    @PatchMapping("/reservation/approve")
    public void approveReservation(@RequestParam Long userId,
                                   @RequestParam Long reservationId){
        reservationService.approveReservation(userId, reservationId);
    }

}
