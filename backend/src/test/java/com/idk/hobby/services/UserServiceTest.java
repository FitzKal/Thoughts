package com.idk.hobby.services;

import com.idk.hobby.converters.UserConverter;
import com.idk.hobby.models.User;
import com.idk.hobby.models.UserDTO;
import com.idk.hobby.repositories.UserRepository;
import com.idk.hobby.testUtils.TestUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.BDDMockito.given;


import static org.mockito.Mockito.verify;


import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private static final TestUtils testUtils = new TestUtils();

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
        var userToRetrieve = testUtils.mockUser();
        var targetUser = testUtils.mockUserDTO();
        given(userRepository.findById(testUtils.getId())).willReturn(Optional.ofNullable(userToRetrieve));
        given(userConverter.userTOUserDTOConverter(userToRetrieve)).willReturn(targetUser);
        //When
        var retrieved = underTest.getUserById(testUtils.getId());
        //Then
        assertEquals(retrieved,targetUser);

    }

    @Test
    void getAllUsers() {
        //Given
        List<UserDTO> userList = new ArrayList<>();
        userList.add(testUtils.mockUserDTO());
        List <User> users = new ArrayList<>();
        users.add(testUtils.mockUser());
        given(userRepository.findAll()).willReturn(users);
        given(userConverter.userTOUserDTOConverter(testUtils.mockUser())).willReturn(testUtils.mockUserDTO());
        //When
        var returnedList = underTest.getAllUsers();
        //Then
        assertEquals(userList,returnedList);
    }

    @Test
    void deleteUserById() {
        //Given

        //When
        underTest.deleteUserById(testUtils.getId());
        //Then
        verify(userRepository).deleteById(testUtils.getId());
    }

    @Test
    void editUser() {
        //Given

        //When

        //Then
    }
}