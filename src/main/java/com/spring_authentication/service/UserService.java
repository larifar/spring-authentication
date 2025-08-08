package com.spring_authentication.service;

import com.spring_authentication.model.AppUser;
import com.spring_authentication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public AppUser save(AppUser user){
        if (user.getUsername() !=null && user.getPassword() !=null){
            user.setPassword(encoder.encode(user.getPassword()));
            return repository.save(user);
        }
        throw new RuntimeException("Não foi possível salvar usuário sem dados obrigatórios.");
    }
}
