package com.idk.hobby.services;

import com.idk.hobby.enums.Role;
import com.idk.hobby.exceptions.IncorrectCredentialException;
import com.idk.hobby.exceptions.IncorrectPasswordException;
import com.idk.hobby.models.LoginRequestDTO;
import com.idk.hobby.models.LoginResponseDTO;
import com.idk.hobby.models.RegisterUserDTO;
import com.idk.hobby.models.User;
import com.idk.hobby.repositories.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthenticationService {
    private UserRepository userRepository;
    private JWTService jwtService;
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }

    public LoginResponseDTO loginUser(LoginRequestDTO loginRequestDTO){
        if (checkIfUserExistsByUsername(loginRequestDTO.getUsername())){
            User user = userRepository.findByUserName(loginRequestDTO.getUsername());
            if (passwordEncoder().matches(loginRequestDTO.getPassword(),user.getPassword()))
                return LoginResponseDTO.builder().userName(user.getUserName())
                        .token(jwtService.generateToken(user.getUserName()))
                        .role(user.getRole()).build();
            else{
                throw new IncorrectPasswordException("The password is incorrect.");
            }
        }
        throw new IncorrectCredentialException("There is no existing user with the given username.");
    }

    public LoginResponseDTO registerUser(RegisterUserDTO registerUserDTO){
        if (!checkIfUserExistsByUsername(registerUserDTO.getUserName())
                || !checkIfUserExistsByEmail(registerUserDTO.getEmail())){
            String token = jwtService.generateToken(registerUserDTO.getUserName());
            User newUser = User.builder().userName(registerUserDTO.getUserName())
                    .email(registerUserDTO.getEmail())
                    .password(passwordEncoder().encode(registerUserDTO.getPassword()))
                    .role(Role.USER)
                    .build();
            userRepository.save(newUser);
            return LoginResponseDTO.builder().userName(newUser.getUserName())
                    .role(newUser.getRole())
                    .token(token).build();
        }
        throw new IncorrectCredentialException("There is an existing user with the same email or username");
    }

    public String logout(HttpServletRequest request){
        jwtService.addToBlackList(request);
        return "You have been successfully logged out.";
    }

    private boolean checkIfUserExistsByUsername(String userName){
        return userRepository.existsByUserName(userName);
    }

    private Boolean checkIfUserExistsByEmail(String email){
        return userRepository.existsByEmail(email);
    }
}
