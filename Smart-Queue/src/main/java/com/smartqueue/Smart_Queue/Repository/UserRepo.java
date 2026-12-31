package com.smartqueue.Smart_Queue.Repository;

import com.smartqueue.Smart_Queue.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    //to search the user by email
    //also use the mobile number for finding but i use email so i create find by email methods
    Optional<User> findByEmail(String email);

    //check email already exits or not
    boolean existsByEmail(String email);

    //check mobile number is already exits or not
    boolean existsByMobile(String mobileNumber);
}
