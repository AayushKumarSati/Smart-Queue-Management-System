package com.smartqueue.Smart_Queue.Controller;

import com.smartqueue.Smart_Queue.DTO.AuthResponse;
import com.smartqueue.Smart_Queue.DTO.SignInRequest;
import com.smartqueue.Smart_Queue.DTO.SignUpRequest;
import com.smartqueue.Smart_Queue.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    //constructor injection
    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;


    }

    //start the SignUp(Register) API EndPoints

    @PostMapping("/signup")
    public String signUp(@Valid @RequestBody SignUpRequest signUpRequest) {
        return authService.userRegister(signUpRequest);


    }

    //SignIn(Login) API EndPoints
    @PostMapping("/signin")
    public AuthResponse signIn(@Valid @RequestBody SignInRequest signInRequest) {
        return authService.signIn(signInRequest);

    }

}
