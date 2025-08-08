package com.spring_authentication.service;

import com.spring_authentication.model.AppUser;
import com.spring_authentication.model.UserPrincipals;
import com.spring_authentication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser user = repository.findByUsername(username);
        if(user ==null){
            throw new UsernameNotFoundException("Usuário não encontrado.");
        }

        return new UserPrincipals(user);
    }
}
