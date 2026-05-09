package com.example.movietickerreservation.scheduler;

import com.example.movietickerreservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class Scheduler {
    private final ReservationService reservationService;

    @Scheduled(fixedRate = 10*60*1000)
    public void deleteExpired(){
        reservationService.deleteExpiredReservations();
    }
}
