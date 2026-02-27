package com.MajorProject.GfgMajorProject.dto;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/***
 *
 *  @Column(unique = true,nullable = false)
 *     private String email;
 *
 *     //phoneNumber
 *     @Column(unique = true,nullable = false)
 *     private String contactNo;
 *
 *     @Column(nullable = false)
 *     private String name;
 *
 *
 *     private UserType userType; //admin
 *
 *     private String authority; //user,admin -> [user admin]
 *
 *     private String password;
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequestDto{
    @NotBlank(message = "email shall be provided")
    private String email;


    @NotBlank(message = "contact shall be provided")
     private String contactNo;

    @NotBlank(message = "name shall be provided")
     private String name;

    @NotBlank(message = "password shall be provided")
    private String password;



}