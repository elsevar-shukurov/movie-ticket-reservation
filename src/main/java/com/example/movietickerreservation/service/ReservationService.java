package com.example.movietickerreservation.service;

import com.example.movietickerreservation.dao.entity.Movie;
import com.example.movietickerreservation.dao.entity.Reservation;
import com.example.movietickerreservation.dao.entity.User;
import com.example.movietickerreservation.dao.repository.MovieRepository;
import com.example.movietickerreservation.dao.repository.ReservationRepository;
import com.example.movietickerreservation.dao.repository.UserRepository;
import com.example.movietickerreservation.dto.*;
import com.example.movietickerreservation.enums.Role;
import com.example.movietickerreservation.mapper.MovieMapper;
import com.example.movietickerreservation.mapper.ReservationMapper;
import com.example.movietickerreservation.mapper.UserMapper;
import com.example.movietickerreservation.enums.ReservationStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {
    final UserRepository userRepository;
    final MovieRepository movieRepository;
    final ReservationRepository reservationRepository;

    public void createUser(UserRequestDto userRequestDto){
        User user= UserMapper.toEntity(userRequestDto);

        userRepository.save(user);
    }

    public void changeStatus(Long id){
        User user= fetchUserIfExists(id);

        user.setActive(!user.getActive());

        userRepository.save(user);
    }

    public void createMovie(MovieRequestDto movieRequestDto){
        Movie movie= MovieMapper.toEntity(movieRequestDto);

        movieRepository.save(movie);
    }

    public List<MovieResponseDto> getAllMovies(){
        List<MovieResponseDto> dtoList= movieRepository.findAll().stream().
                map(m->MovieMapper.toDto(m)).toList();
        return dtoList;
    }

    public void createReservation(ReservationRequestDto reservationRequestDto){
        Reservation reservation= ReservationMapper.toEntity(reservationRequestDto);

        User user= fetchUserIfExists(reservation.getUserId());

        if(!user.getActive()){
            throw new RuntimeException("user is not active");
        }

        Movie movie= fetchMovieIfExists(reservation.getMovieId());

        if(movie.getAvailableSeats()<1){
            throw new RuntimeException("movie is not available");
        }
        if(reservationRepository.countByUserIdAndStatus(user.getId(), ReservationStatus.APPROVED)>=5){
            throw new RuntimeException("User has too many reservations");
        }

        reservationRepository.save(reservation);
    }

    @Transactional
    public void approveReservation(Long userId, Long reservationId){
        Reservation reservation = fetchReservationIfExists(reservationId);
        User user= fetchUserIfExists(userId);

        if(!user.getActive()){
            throw new RuntimeException("user is not active");
        }
        if(!user.getRole().equals(Role.ADMIN)){
            throw new RuntimeException("user is not admin");
        }

        if(reservation.getStatus() != ReservationStatus.PENDING){
            throw new RuntimeException("Reservation is not in PENDING status");
        }

        Movie movie = fetchMovieIfExists(reservation.getMovieId());

        if(movie.getAvailableSeats() < 1){
            throw new RuntimeException("No available seats");
        }

        reservation.setStatus(ReservationStatus.APPROVED);
        reservation.setApprovedAt(LocalDateTime.now());

        movie.setAvailableSeats(movie.getAvailableSeats() - 1);

        reservationRepository.save(reservation);
        movieRepository.save(movie);
    }


    private User fetchUserIfExists(Long id){
        var user= userRepository.findById(Math.toIntExact(id));
        if(user.isEmpty()){
            throw new RuntimeException("User not found");
        }
        return user.get();
    }

    private Movie fetchMovieIfExists(Long id){
        var movie= movieRepository.findById(Math.toIntExact(id));
        if(movie.isEmpty()){
            throw new RuntimeException("Movie not found");
        }
        return movie.get();
    }
    public Reservation fetchReservationIfExists(Long id){
        var reservation= reservationRepository.findById(Math.toIntExact(id));
        if(reservation.isEmpty()){
            throw new RuntimeException("Reservation not found");
        }
        return reservation.get();
    }
    @Transactional
    public void deleteExpiredReservations(){
        LocalDateTime cutoff = LocalDateTime.now().minusHours(1);

        List<Reservation> expiredReservations =
                reservationRepository.findByStatusAndCreatedAtBefore(
                        ReservationStatus.PENDING, cutoff
                );

        if(!expiredReservations.isEmpty()){
            reservationRepository.deleteAll(expiredReservations);
        }
    }

}
