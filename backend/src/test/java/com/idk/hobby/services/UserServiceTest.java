package com.idk.hobby.services;

import com.idk.hobby.converters.UserConverter;
import com.idk.hobby.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    @Mock
    private static UserRepository userRepository;

    @Mock
    private static UserConverter userConverter = Mappers.getMapper(UserConverter.class);

    @InjectMocks
    private static UserService underTest;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void getUserById() {
        //Given

        //When

        //Then
    }

    @Test
    void getAllUsers() {
    }

    @Test
    void deleteUserById() {
    }

    @Test
    void editUser() {
    }
}