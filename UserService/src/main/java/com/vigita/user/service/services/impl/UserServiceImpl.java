package com.vigita.user.service.services.impl;

import com.vigita.user.service.entities.Hotel;
import com.vigita.user.service.entities.Rating;
import com.vigita.user.service.entities.User;
import com.vigita.user.service.external.services.HotelService;
import com.vigita.user.service.external.services.RatingService;
import com.vigita.user.service.exceptions.ResourceNotFoundException;
import com.vigita.user.service.repositories.UserRepository;
import com.vigita.user.service.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RatingService ratingService; //  Feign Client instead of RestTemplate
    //  @Autowired
    //private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(Long userId) {
        // Fetch user from DB
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + userId + " not found!"));

        //  Fetch ratings from Rating Service via Feign
        List<Rating> ratings = ratingService.getRatingsByUserId(userId);
        logger.info("Ratings fetched for user {}: {}", userId, ratings);

        //  For each rating, get the hotel details via Feign
        List<Rating> ratingList = ratings.stream().map(rating -> {
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
            rating.setHotel(hotel);
            return rating;
        }).collect(Collectors.toList());

        //  Set ratings to user
        user.setRatings(ratingList);
        return user;
    }
}
