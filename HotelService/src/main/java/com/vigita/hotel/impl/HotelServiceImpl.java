package com.vigita.hotel.impl;

import com.vigita.hotel.entities.Hotel;
import com.vigita.hotel.exceptions.ResourceNotFoundException.ResourceNotFoundException;
import com.vigita.hotel.repositories.HotelRepository;
import com.vigita.hotel.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {


    @Autowired
    private HotelRepository hotelRepository;
    //to induce injection without manually creating bean

    @Override
    public Hotel create(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepository.findAll();
        //will return list of queries without writing manual queries
    }

    @Override
    public Hotel get(Long id) {
        return hotelRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("hotel with given ID not found!!"));
    }
}
