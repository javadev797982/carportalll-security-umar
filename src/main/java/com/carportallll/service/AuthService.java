package com.carportallll.service;

import com.carportallll.entity.User;
import com.carportallll.payload.LoginDto;
import com.carportallll.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtService jwtService;

    public String authenticate(LoginDto dto){
      //firstly will check user is exist or not
        Optional<User> opUsername = userRepository.findByUsername(dto.getUsername());
        if (opUsername.isPresent()){
            User user = opUsername.get();
            //if user is present then will compare the raw password(from dto) with encrypted password/
            boolean status = BCrypt.checkpw(dto.getPassword(), user.getPassword());
            if (status){
               // id the status is true then generate token
            return jwtService.generateToken(user.getUsername());

            }

        }
        return null;
    }
}
