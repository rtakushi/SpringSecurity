package com.Aula2.SpringSecurity.Service;

import com.Aula2.SpringSecurity.Repository.UserRepositorio;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class UserServico implements UserDetailsService {

    UserRepositorio userRepositorio;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepositorio.findByLogin(username);
    }
}
