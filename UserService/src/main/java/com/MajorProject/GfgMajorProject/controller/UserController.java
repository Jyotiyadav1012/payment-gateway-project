package com.MajorProject.GfgMajorProject.controller;

import com.MajorProject.GfgMajorProject.UserServiceImpl;
import com.MajorProject.GfgMajorProject.dto.UserRequestDto;
import com.MajorProject.GfgMajorProject.model.User;
import com.MajorProject.GfgMajorProject.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    //change it to UserResponseDto
    @PostMapping("/addUpdate")
    public ResponseEntity<User> addUpdateUser(@RequestBody UserRequestDto userRequestDto) throws JsonProcessingException {
        User updatedUser = userService.addUpdateUser(userRequestDto);
        if(updatedUser == null){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(updatedUser,HttpStatus.OK);
    }

    //make a transaction here

}
