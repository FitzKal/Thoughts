package com.idk.hobby.converters;

import com.idk.hobby.models.User;
import com.idk.hobby.models.UserDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserConverter {
    User userDTOToUserConverter(UserDTO userDTO);
    UserDTO userTOUserDTOConverter (User user);
}
