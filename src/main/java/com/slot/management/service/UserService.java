package com.slot.management.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.catalina.User;
import org.snakeyaml.engine.v2.exceptions.DuplicateKeyException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.dto.UserDTO;
import com.dto.UserResponse;
import com.slot.management.model.user;

import io.swagger.v3.oas.models.responses.ApiResponse;
import org.


@Service 
public class UserService {
    private final List<User>users=new ArrayList<>();
    private int idCounter=1;
    private final PasswordEncoder passwordEncoder;
    public UserResponse register(UserDTO requestUser){
        String email=normalizeEmail(user.getEmail());
        boolean emailExists=users.stream().anyMatch(u ->u.getEmail().equalsIgnoreCase(email));
        if(emailExists){
            throw new DuplicateKeyException(message:"An account with this email is already exist");
        }

        User user=new User(
        idCounter++;
        requestUser.getFirstname(),
        requestUser.getLastname(),
        email,
        passwordEncoder.encode(requestUser.getPassword())
        );

        users.add(user);
        return toResponse(user);
    }

    public String normalizeEmail(String email){
       return email.trim().toLowerCase(); 
    }

    public UserResponse toResponse(user user){
        return new UserResponse(
            user.getId(),
        )
    }
}

/*register
getAllUsers
getUserId
updateUser
deleteUSer */