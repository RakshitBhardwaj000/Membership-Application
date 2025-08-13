package com.firstclub.membership.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.firstclub.membership.dto.UserCreationRequest;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.repository.UserRepository;
import com.firstclub.membership.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(UserCreationRequest request) {
        User user = User.builder().name(request.getName()).email(request.getEmail()).build();
        User savedUser = userRepository.saveAndFlush(user);
        return savedUser;
    }

    @Override
    public User getUser(Long id) {
        User user = userRepository.findAllById(List.of(id)).get(0);
        return user;
    }

}
