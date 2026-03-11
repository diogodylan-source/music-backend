package com.diogo.musicsite;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Cadastrar usuário
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    // Login simples (SEM segurança ainda)
    @PostMapping("/login")
    public String login(@RequestBody User loginRequest) {

        Optional<User> user = userRepository.findByEmail(loginRequest.getEmail());

        if (user.isPresent() &&
                user.get().getPassword().equals(loginRequest.getPassword())) {

            return "Login realizado com sucesso!";
        }

        return "Email ou senha inválidos.";
    }
}