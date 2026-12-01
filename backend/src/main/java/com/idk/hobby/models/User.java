package com.idk.hobby.models;

import com.idk.hobby.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Users")
@Data
@RequiredArgsConstructor
@Builder
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(unique = true)
    private String userName;
    @Column(unique = true)
    private String email;
    private String password;
    @Enumerated(value = EnumType.STRING)
    private Role role;
}
