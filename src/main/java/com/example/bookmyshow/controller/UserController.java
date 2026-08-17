package com.example.bookmyshow.controller;

import com.example.bookmyshow.dto.ResponseStatus;
import com.example.bookmyshow.dto.SignUpRequestDTO;
import com.example.bookmyshow.dto.SignUpResponseDTO;
import com.example.bookmyshow.models.User;
import com.example.bookmyshow.service.UserService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController{
    //object form
    private final UserService userService;
    //@Autowired
    //constructor
     public UserController(UserService userService){

        this.userService =userService;
    }

    @PostMapping("/signup")
    public SignUpResponseDTO signUp(
           @RequestBody SignUpRequestDTO request
    ) {

        SignUpResponseDTO response = new SignUpResponseDTO();
        User user = userService.signUp(
                request.getEmail(),
                request.getPassword()
        );
        response.setUserId(user.getId());
        response.setStatus(ResponseStatus.SUCCESS);
        response.setMessage("User successfully signed up");

        /*try {
            User user = userService.signUp(request.getEmail(),
                    request.getPassword());
            response.setStatus(ResponseStatus.SUCCESS);
            response.setMessage("User successfully signed up");

        } catch (Exception ex) {
            response.setStatus(ResponseStatus.FAILED);
            response.setMessage(ex.getMessage());
       */
        return response;
    }


}
