package com.Aula2.SpringSecurity.Repository;

import com.Aula2.SpringSecurity.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepositorio extends JpaRepository<User, Long> {

    UserDetails findByLogin(String role);

}
