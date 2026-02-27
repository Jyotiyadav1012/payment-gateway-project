package com.MajorProject.GfgMajorProject.service;

import com.MajorProject.CommonConstants;
import com.MajorProject.GfgMajorProject.dto.UserRequestDto;
import com.MajorProject.GfgMajorProject.model.User;
import com.MajorProject.GfgMajorProject.model.UserType;
import com.MajorProject.GfgMajorProject.repository.UserRepo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService implements UserDetailsService {
    @Value("${user.authority}")
    private String userAuthority;

    @Value("${admin.authority}")
    private String adminAuthority;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public User addUpdateUser(UserRequestDto userRequestDto) throws JsonProcessingException {
        User user = User.builder()
                .authority(userAuthority)
                .email(userRequestDto.getEmail())
                .contactNo(userRequestDto.getContactNo())
                .userType(UserType.USER)
                .name(userRequestDto.getName())
                .password(passwordEncoder.encode(userRequestDto.getPassword()))
                .isAccountNonExpired(true).isAccountNonLocked(true).isCredentialsNonExpired(true).isEnabled(true).build();

        User isExistingUser = userRepo.findByContactNo(userRequestDto.getContactNo());
        JSONObject currentUser = new JSONObject();
        currentUser.put(CommonConstants.CONTACT,user.getContactNo());
        currentUser.put(CommonConstants.EMAIL,user.getEmail());
        currentUser.put(CommonConstants.NAME,user.getName());
        currentUser.put(CommonConstants.IS_NEW_USER,"true");

        if(isExistingUser!=null){
            //no need to wallet
            currentUser.put(CommonConstants.IS_NEW_USER,"false");
        }

        user = userRepo.save(user);
        //validation
        currentUser.put(CommonConstants.USER_ID,user.getId());

        //new user has been added
        kafkaTemplate.send(CommonConstants.USER_ALTERATION_TOPIC,objectMapper.writeValueAsString(currentUser));

        return user;
    }

    @Override
    public UserDetails loadUserByUsername(String contactNo) throws UsernameNotFoundException {
        return userRepo.findByContactNo(contactNo);
    }
}
