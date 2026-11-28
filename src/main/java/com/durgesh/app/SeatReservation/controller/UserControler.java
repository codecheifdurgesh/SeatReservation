package com.durgesh.app.SeatReservation.controller;

import com.durgesh.app.SeatReservation.model.UserEntity;
import com.durgesh.app.SeatReservation.service.UserService;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Builder
public class UserControler {

    private final UserService userService;

    public UserControler(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/createuser")
    public ResponseEntity<Void> createUser(@RequestBody UserEntity user) {
        log.info("Received request to create user : {}", user);
        userService.createUser(user);
        log.info("User has been saved: {}", user.getUserId());
        return ResponseEntity.ok().build();
    }

}
