package com.spring_authentication.service;

import com.spring_authentication.model.AppUser;
import com.spring_authentication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JWTService jwtService;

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

    public String login(AppUser user) {
        Authentication authentication =
                authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));//recebe um objeto Auhtentication (caixa sem carimbo, e devolve com carimbo)

        if(authentication.isAuthenticated()){ //verifica se esta autenticado
            return jwtService.generateToken(user.getUsername());
        }
        return "Fail";
    }

}
