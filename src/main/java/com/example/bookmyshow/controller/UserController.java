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

@Controller
public class UserController{
    //object form
    private UserService userService;
    //@Autowired
    //constructor
    UserController(UserService userService){
        this.userService =userService;
    }
    public SignUpResponseDTO SignUp(
            SignUpRequestDTO request
    ) {
        SignUpResponseDTO response = new SignUpResponseDTO();
        try {
            User user = userService.SignUp(request.getEmail(),
                    request.getPassword());
            response.setStatus(ResponseStatus.SUCCESS);
            response.setMessage("User successfully signed up");

        } catch (Exception ex) {
            response.setStatus(ResponseStatus.FAILED);
            response.setMessage(ex.getMessage());
        }
        return response;
    }


}
