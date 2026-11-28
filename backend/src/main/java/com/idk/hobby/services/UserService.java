package com.idk.hobby.services;

import com.idk.hobby.converters.UserConverter;
import com.idk.hobby.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private UserRepository userRepository;
    private UserConverter userConverter;

    

}
