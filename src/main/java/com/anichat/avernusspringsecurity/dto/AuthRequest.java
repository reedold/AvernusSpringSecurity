package com.anichat.avernusspringsecurity.dto;


import com.anichat.avernusspringsecurity.model.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class AuthRequest {


    private String username;
    private String password;
    private Role role;


}
