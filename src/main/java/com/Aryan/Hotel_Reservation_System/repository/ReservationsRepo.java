package com.Aryan.Hotel_Reservation_System.repository;

import com.Aryan.Hotel_Reservation_System.entities.Reservations;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ReservationsRepo extends JpaRepository<Reservations,Integer> {
}
