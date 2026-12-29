package com.smartqueue.Smart_Queue.Service;

import com.smartqueue.Smart_Queue.DTO.SignInRequest;
import com.smartqueue.Smart_Queue.DTO.SignUpRequest;
import com.smartqueue.Smart_Queue.Entity.User;
import com.smartqueue.Smart_Queue.Enums.Roles;
import com.smartqueue.Smart_Queue.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    //where i write the whole business logic and use Constructor injection

    private final UserRepo userRepo;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //constructor of the class
    @Autowired
    public AuthService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    //main logic of the user registration function
    //SignUp Business Logic

    public String userRegister(SignUpRequest signUpRequest) {

        //check email already register or not
        if (userRepo.existsByEmail(signUpRequest.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exits..");
        }

        //check mobile number is already register or not
        if (userRepo.existsByMobile(signUpRequest.getMobile())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Mobile number is already exits..");
        }

        //otherwise register it
        User user = new User();
        user.setName(signUpRequest.getName());
        user.setEmail(signUpRequest.getEmail());
        user.setMobile(signUpRequest.getMobile());

        //password encrypted
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));

        //set default rele with costumer
        // Assign CUSTOMER role by default to every public registration.
        // STAFF and ADMIN accounts can only be created through authorized processes.
        user.setRole(Roles.CUSTOMER);

        //save in the database
        userRepo.save(user);

        return "Customer Registered Successfully!";

    }


    //Login Business Logic

    public String signIn(SignInRequest signInRequest) {

        // Find user by email
        User user = userRepo.findByEmail(signInRequest.getEmail()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password."));

        // Password verification
        boolean isPasswordMatch = passwordEncoder.matches(signInRequest.getPassword(), user.getPassword());

        // Check password matches or not
        if (!isPasswordMatch) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }

        return "Login successful. Welcome " + user.getName();
    }


}
