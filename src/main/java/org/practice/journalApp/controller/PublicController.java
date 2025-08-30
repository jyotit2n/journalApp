package org.practice.journalApp.controller;

import org.practice.journalApp.entity.User;
import org.practice.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    public String health(){
        return "OK";
    }

    @PostMapping
    @RequestMapping("/create-user")
    public ResponseEntity<User> addUser(@RequestBody User user){
        try {
            User user1 = userService.saveNewUser(user);
            return new ResponseEntity<>(user1, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}
