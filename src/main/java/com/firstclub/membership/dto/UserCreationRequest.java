package com.firstclub.membership.dto;

import lombok.Data;

@Data
public class UserCreationRequest {
    private String name;
    private String email;
}
