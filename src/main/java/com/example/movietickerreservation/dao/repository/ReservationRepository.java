package com.example.movietickerreservation.dao.repository;

import com.example.movietickerreservation.dao.entity.Movie;
import com.example.movietickerreservation.dao.entity.Reservation;
import com.example.movietickerreservation.dao.entity.User;
import com.example.movietickerreservation.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    List<Reservation> findByStatusAndCreatedAtBefore(ReservationStatus status, LocalDateTime time);
    Integer countByUserIdAndStatus(Long userId, ReservationStatus status);

}
