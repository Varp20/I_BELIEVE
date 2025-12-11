package com.prudelyuk.arizona.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginRequest {
    private String name;
    private String email;
    private String password;



}