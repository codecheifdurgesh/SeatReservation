package com.durgesh.app.SeatReservation.service;

import com.durgesh.app.SeatReservation.model.UserEntity;
import com.durgesh.app.SeatReservation.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(UserEntity user) {
        UUID userId = UUID.randomUUID();
        user.setUserId(userId);
        userRepository.save(user);
    }
}
