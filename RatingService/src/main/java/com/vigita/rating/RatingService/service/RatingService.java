package com.vigita.rating.RatingService.service;

import com.vigita.rating.RatingService.entities.Rating;

import java.util.List;

public interface RatingService {


    //create
    Rating create(Rating rating);

    //get all ratings
    List<Rating> getRatings();


    //get all by userId
    List<Rating> getRatingByUserId(Long userId);


    //get all by hotelId
    List<Rating> getRatingByHotelId(Long hotelId);

}
