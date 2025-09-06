package com.Aryan.Hotel_Reservation_System.services;


import com.Aryan.Hotel_Reservation_System.entities.Reservations;
import com.Aryan.Hotel_Reservation_System.repository.ReservationsRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


   @Service
   public class ReservationsService {

    @Autowired
    private ReservationsRepo reservationsRepo;


    public Reservations createReservation(Reservations reservations){
        reservations.setDate(LocalDateTime.now());
      return this.reservationsRepo.save(reservations);
    }



    public Reservations updateReservation(Reservations reservations, Integer id){

      Reservations cat = this.reservationsRepo.findById(id).orElseThrow(()-> new RuntimeException("Reservation not found by id: " + id));

      cat.setName(reservations.getName());
      cat.setDate(LocalDateTime.now());
      cat.setContact_no(reservations.getContact_no());
      cat.setRoom_no(reservations.getRoom_no());

     return this.reservationsRepo.save(cat);
    }



    public Reservations getById(Integer id){
        return this.reservationsRepo.findById(id).orElseThrow(()-> new RuntimeException("Reservation not found by id: "+id));
    }


    public List<Reservations> getAll(){
        List<Reservations> cat;
        cat = this.reservationsRepo.findAll();
        return cat;
    }



     public void deleteReservation(Integer id){
         Reservations cat = this.reservationsRepo.findById(id).orElseThrow(()-> new RuntimeException("Reservation not found by id: "+id));
         this.reservationsRepo.deleteById(id);
     }

}
