package com.vigita.hotel.controllers;

import com.vigita.hotel.entities.Hotel;
import com.vigita.hotel.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {



    @Autowired
    private HotelService hotelService;

    //create
    @PostMapping public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel) {
        //Hotel hotel1 = hotelService.create(hotel);
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.create(hotel));

    }
//get by hotelID
        @GetMapping("/{hotelId}") public ResponseEntity<Hotel> createHotel(@PathVariable Long hotelId) {

        return ResponseEntity.status(HttpStatus.OK).body(hotelService.get(hotelId));
        }


        //getAll
       @GetMapping
        public ResponseEntity<List<Hotel>> getAll(){
            return ResponseEntity.ok(hotelService.getAll());
        }



    }


