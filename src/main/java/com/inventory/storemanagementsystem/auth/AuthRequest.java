package com.inventory.storemanagementsystem.auth;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;

    // getters & setters
}
