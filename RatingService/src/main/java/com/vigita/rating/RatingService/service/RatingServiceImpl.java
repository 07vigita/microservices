package com.vigita.rating.RatingService.service;

import com.vigita.rating.RatingService.entities.Rating;
import com.vigita.rating.RatingService.repositories.RatingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService{

    //interface provides security from unauthorised access

    @Autowired
    private RatingRepo repository;

    @Override
    public Rating create(Rating rating) {
        Rating rating1 = new Rating();
        rating1.setRatingId(rating.getRatingId());
        rating1.setHotelId(rating.getHotelId());
        rating1.setUserId(rating.getUserId());
        return repository.save(rating);
    }

    @Override
    public List<Rating> getRatings() {
        return repository.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(Long hotelId) {
        return repository.findByHotelId(hotelId);
    }
}
