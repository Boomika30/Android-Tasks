package com.example.MessageWebservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void  registerUser(User user){
        if (user.getEmail().isEmpty() || user.getUsername().isEmpty() || user.getUserPhone() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Empty fields");
        } else if (userRepository.findByEmail(user.getEmail()).isPresent() || userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists");
        }  else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setConfirmPassword(passwordEncoder.encode(user.getConfirmPassword()));
            System.out.println("Phone : " + user.getUserPhone());
            userRepository.insertSignUp(user.getUsername(), user.getEmail(), user.getUserPhone(), user.getPassword(), user.getConfirmPassword());
        }
    }
}
