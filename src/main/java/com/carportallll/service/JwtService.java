package com.carportallll.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.Date;

@Service
public class JwtService {
//in @value annotation we give key name which is present in application.properties file.
    @Value("${jwt.key-secret}")
    private String algorithmKey;
    @Value("${jwt.issuer-details}")
    private String issuer;
    @Value("${jwt.expiry-time}")
    private int expiry;

    private Algorithm algorithm;

//this method automatacally when we run the project//now Algorithm and signature is the part of algorithm.
    @PostConstruct
    public void postConstruct() throws UnsupportedEncodingException {
        //here this reference variable( algorithm)- consists of signature and Algorithm
        algorithm = Algorithm.HMAC256(algorithmKey);
    }
    //while generating the token there should be 3 part-1.header.2 body. 3. Signature
    //inside payload 3 things i wll put-1. issuer, 2.expiry time. 3. username
    public String generateToken(String username){
     return JWT.create()
                .withClaim("name",username)
                .withExpiresAt(new Date(System.currentTimeMillis()+expiry))
                .withIssuer(issuer)
                .sign(algorithm);
    }
    //will supply token and extract username//algorithm variable has 2 things 1.algorithm that i am using 2. algorithm key
    //build()- verify expiry time automatically
    //verifying token here in this method
    public String getUsername(String token){
        DecodedJWT decodedJWT = JWT.require(algorithm)
                .withIssuer(issuer)
                .build()
                .verify(token);
        return decodedJWT.getClaim("name").asString();//claim()-means name of user
    }
}
