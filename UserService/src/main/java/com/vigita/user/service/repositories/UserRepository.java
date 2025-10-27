package com.vigita.user.service.repositories;

import com.vigita.user.service.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

    //this repo is used to
    // add , save and delete and all these methods are already written , so no need to write here anything
}
