package com.restaurant.session18bai1.dto.request;

import lombok.Data;

@Data
public class RegisterRequest {
    private String phone;
    private String email;
    private String password;
}