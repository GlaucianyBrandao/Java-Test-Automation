package com.example.aula_teste_05_08.controllers;

import com.example.aula_teste_05_08.models.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping()
    public ResponseEntity<List<User>> pegarInformacoes(){
        List<User> usuarios =  new ArrayList<>();
        User user =  new User(1L, "João", "teste@gmail.com");
        usuarios.add(user);
        usuarios.add(user);
        usuarios.add(user);
        usuarios.add(user);
        return ResponseEntity.ok(usuarios);
    }
}
