package com.vigita.user.service.external.services;

import com.vigita.user.service.entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Map;

@FeignClient(name="RATINGSERVICE")
public interface RatingService {

    @GetMapping("/ratings/users/{userId}") // 👈 endpoint from Rating Service
    List<Rating> getRatingsByUserId(@PathVariable("userId") Long userId);
}


//    @PostMapping("/ratings")
//    Rating createRating( Rating values);
    //when we don't have user defined values then we can use map in createRating(Map<Long,objects>)



