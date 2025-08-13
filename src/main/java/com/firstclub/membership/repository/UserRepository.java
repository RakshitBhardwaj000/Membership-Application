package com.firstclub.membership.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.firstclub.membership.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
