package com.carportallll.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JWTFilter jwtFilter;

    //will configure here which url to secured/ which url to be open
    //in this method automatically 1 object of HttpSecurity will be created.
    //we will inject in http object, that which url to  be open, which url need not to secure
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf().disable().cors().disable();//by disabling csrf() allow me in dev environment to test from postman/Angular...//csrf()-secure from forgury url by enabling//cors()-will avoid accessing the backend api of mine through different-2 frontend technologies
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);//"Before checking username & password, first check JWT token."
          //http.addFilterBefore(jwtFilter, AuthenticationFilter.class);// this not working
        //haap
        //http.authorizeHttpRequests().anyRequest().permitAll();//any http request is permitted
        //which url is permit all, and which url u can access only with the valid token// configure here
        http.authorizeHttpRequests()
                .requestMatchers("/api/v1/auth/login","/api/v1/auth/user/sign-up")
                .permitAll()
                .requestMatchers("/api/v1/car").hasRole("USER")
                .anyRequest().authenticated();
        return http.build();

    }
}
