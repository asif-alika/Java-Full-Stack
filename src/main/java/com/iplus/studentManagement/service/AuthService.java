package com.iplus.studentManagement.service;

import com.iplus.studentManagement.entity.UserEntity;
import com.iplus.studentManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public void signup(UserEntity user) {
        // simple check (you can add more validations)
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists!");
        }

        // TODO: encode password with BCryptPasswordEncoder before saving
        userRepository.save(user);
    }
}
