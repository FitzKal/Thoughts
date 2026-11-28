package com.idk.hobby.interfaces;

import com.idk.hobby.models.UserDTO;

import java.util.List;

public interface UserManageMethods {
    UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
    String deleteUserById(Long id);
    UserDTO editUser(Long id, UserDTO userDTO);
    UserDTO saveUser(UserDTO userDTO);


}
