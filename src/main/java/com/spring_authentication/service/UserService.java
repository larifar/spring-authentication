package com.spring_authentication.service;

import com.spring_authentication.model.AppUser;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public AppUser save(AppUser user){
        if (user.getUsername() !=null && user.getPassword() !=null){
            return user;
        }
        throw new RuntimeException("Não foi possível salvar usuário sem dados obrigatórios.");
    }
}
