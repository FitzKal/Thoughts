package com.idk.hobby.services;

import com.idk.hobby.converters.UserConverter;
import com.idk.hobby.exceptions.UserNotFoundException;
import com.idk.hobby.interfaces.UserManageMethods;
import com.idk.hobby.models.User;
import com.idk.hobby.models.UserDTO;
import com.idk.hobby.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService implements UserManageMethods {
    private UserRepository userRepository;
    private UserConverter userConverter;


    @Override
    public UserDTO getUserById(Long id) {
        return userRepository.findById(id).map(userConverter::userTOUserDTOConverter)
                .orElseThrow(() -> new UserNotFoundException("The user doesn't exist."));
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(userConverter::userTOUserDTOConverter)
                .toList();
    }

    @Override
    public String deleteUserById(Long id) {
        userRepository.deleteById(id);
        return "The user with the id of " + id + " was deleted";
    }

    @Override
    public UserDTO editUser(Long id, UserDTO userDTO) {
        var userToEdit = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("The user doesn't exist."));
        userToEdit.setUserName(userDTO.getUserName());
        userToEdit.setPassword(userDTO.getPassword());
        userToEdit.setEmail(userDTO.getEmail());
        userRepository.save(userToEdit);
        return userDTO;
    }

    @Override
    public UserDTO saveUser(UserDTO userDTO) {
        userRepository.save(userConverter.userDTOToUserConverter(userDTO));
        return userDTO;
    }


}
