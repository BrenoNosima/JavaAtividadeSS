package com.bn.springsecurity.repositories;

import com.bn.springsecurity.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface UserRepository extends JpaRepository<User, Long> {

    UserDetails findByLogin(String role);
}
