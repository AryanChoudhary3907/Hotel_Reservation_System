package com.Aryan.Hotel_Reservation_System.controllers;

import com.Aryan.Hotel_Reservation_System.entities.Reservations;
import com.Aryan.Hotel_Reservation_System.services.ReservationsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class ReservationsController {

    @Autowired
    private ReservationsService reservationsService;

    @PostMapping
    public ResponseEntity<Reservations> create(@RequestBody Reservations reservations){
        Reservations cat = this.reservationsService.createReservation(reservations);

        return new ResponseEntity<>(cat, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservations> update(@RequestBody Reservations reservations , @PathVariable Integer id){
        Reservations cat = this.reservationsService.updateReservation(reservations, id);
        return ResponseEntity.ok(cat);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservations> getById(@PathVariable Integer id){

        return ResponseEntity.ok(this.reservationsService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<Reservations>> getAll(){
        return ResponseEntity.ok(this.reservationsService.getAll());
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){
        this.reservationsService.deleteReservation(id);
        return "Deletion Done!";
    }
}
