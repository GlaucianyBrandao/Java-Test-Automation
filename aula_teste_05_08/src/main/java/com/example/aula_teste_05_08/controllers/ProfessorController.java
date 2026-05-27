package com.example.aula_teste_05_08.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    @GetMapping
    public ResponseEntity<String> pegarInformacoes(){
        return ResponseEntity.ok("Informações dos professores");
    }
}
