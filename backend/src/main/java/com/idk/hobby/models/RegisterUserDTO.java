package com.idk.hobby.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class RegisterUserDTO {
    private String userName;
    private String password;
    private String email;
}
