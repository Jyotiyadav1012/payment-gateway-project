package com.MajorProject.GfgMajorProject.config;

//password encoder
//what all url, need what all authentication

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

//to add things related to kafka
@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //if using authroities, use authorities here too
        http
                .authorizeHttpRequests(authorize -> authorize
                                .requestMatchers("/users/addUpdate/**").permitAll()
                                .anyRequest().authenticated()
                        //form login is basic login page
                ).formLogin(withDefaults())
                //return response as http response
                //needed for postman
                .httpBasic(withDefaults())
                //it will not match csrf
                .csrf(csrf -> csrf.disable())
        ;
        return http.build();
    }


    @Bean
    public PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }

}
