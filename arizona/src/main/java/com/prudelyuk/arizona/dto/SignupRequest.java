package com.prudelyuk.arizona.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String name;
    private String email;
    private String avatar;
    private String password;
}