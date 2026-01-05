package com.carportallll.config;

import com.carportallll.entity.User;
import com.carportallll.repository.UserRepository;
import com.carportallll.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Optional;

@Component
public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserRepository userRepository;
    //when we submit that url from postman, that url automatically come to doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) method
    //that url coming to request(object) reference variable automatically
    //this method runs automatically when we submit the url from client(postman)
    //the http request may come with token or without token
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("Authorization");//extracting token fron Authorization key
        System.out.println(token);
    if (token!=null && token.startsWith("Bearer ")){
//the substring()- will help me to start reading a string at a particular index
        String jwtToken = token.substring(7, token.length());
        //System.out.println(jwtToken);
        String username = jwtService.getUsername(jwtToken);//if token is valid gives username
        //purpose of getting username from token is, now take take this username again ill query the db to to get user object(user object consists of username,email,password... complete user details will get)
        Optional<User> opUser = userRepository.findByUsername(username);
        if (opUser.isPresent()){
            User user = opUser.get();
            //we will set this in builtin class UsernamePasswordAuthenticationToken
            // we will set here which user grant the permission//which user can access which feature
            UsernamePasswordAuthenticationToken authenticationToken
                    =new UsernamePasswordAuthenticationToken(user,null,
                    Collections.singleton(new SimpleGrantedAuthority(user.getRole())));//principal - means who has logIn currently//here i have to create collection such that it has 1 value//Collections.singleton()-help in creating 1 value in collection

            authenticationToken.setDetails(new WebAuthenticationDetails(request));//authenticationtoken object has user and request object details both
        //now i am telling spring security allow this particular user to access this particular url
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
        //System.out.println(username);
    }
        filterChain.doFilter(request,response);//doFilter()-help in what need to be done if url come with token and without token
    }
}
