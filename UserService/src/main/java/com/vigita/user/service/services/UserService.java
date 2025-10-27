package com.vigita.user.service.services;

import com.vigita.user.service.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {




    //as this is an interface , we cant create or write body

    // create user
        User saveUser(User user);

        //get all users
    List<User> getAllUser();


    //get single user of given userId
    User getUser(Long userId);

}
