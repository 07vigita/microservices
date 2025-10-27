package com.vigita.hotel.services;

import com.vigita.hotel.entities.Hotel;

import java.util.List;

public interface HotelService {

    //create hote;
    Hotel create(Hotel hotel);

    //getAll
    List<Hotel> getAll();

    //get single hotel
    Hotel get(Long id);
}
