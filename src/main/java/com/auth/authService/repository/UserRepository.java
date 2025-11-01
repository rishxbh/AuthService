package com.auth.authService.repository;

import com.auth.authService.entities.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserInfo, String> {
    public UserInfo findByUsername(String username);
}
