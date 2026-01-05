package com.carportallll.controller;

import com.carportallll.entity.User;
import com.carportallll.payload.LoginDto;
import com.carportallll.repository.UserRepository;
import com.carportallll.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin("http://localhost:4200") // using to interect with angular use in controller class
public class AuthController {

    //not a good practice still doing for sortcut// need to develop Dto,Service...
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AuthService authService;

    @PostMapping("/user/sign-up")
    public ResponseEntity<String> createUser(@RequestBody User user) {
        Optional<User> opEmail = userRepository.findByEmail(user.getEmail());
        if (opEmail.isPresent()) {
            return new ResponseEntity<>("Email id exist", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        Optional<User> opMobile = userRepository.findByMobile(user.getMobile());
        if (opMobile.isPresent()) {
            return new ResponseEntity<>("mobile number exists", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        Optional<User> opUsername = userRepository.findByUsername(user.getUsername());
        if (opUsername.isPresent()) {
            return new ResponseEntity<>("username exists", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        String hashpw = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt(12));//encrypting the object
       user.setPassword(hashpw);//updating user object
        user.setRole("ROLE_USER");//while set the role there is rule give as ROLE_USER(like ROLE_ADMIN,ROLE_OWNER ...)
        userRepository.save(user);
        return new ResponseEntity<>("user created successfully",HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> verifyLogin(@RequestBody LoginDto dto){//can use either @RequestParam/ or @requestBody
        String jwtToken = authService.authenticate(dto);
        if (jwtToken!=null){
            return new ResponseEntity<>(jwtToken,HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Invalid",HttpStatus.NOT_FOUND);
        }

    }
}
