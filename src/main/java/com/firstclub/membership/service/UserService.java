package com.firstclub.membership.service;

import com.firstclub.membership.dto.UserCreationRequest;
import com.firstclub.membership.entity.User;

public interface UserService {
    User createUser(UserCreationRequest request);

    User getUser(Long id);
}
