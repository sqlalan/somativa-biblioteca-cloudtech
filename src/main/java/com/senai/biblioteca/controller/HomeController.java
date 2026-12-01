package com.senai.biblioteca.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    // GET / -> mensagem de boas-vindas
    @GetMapping("/")
    public ResponseEntity<Map<String, String>> inicio() {
        return ResponseEntity.ok(Map.of("mensagem",
                "Bem-vindo ao sistema de gerenciamento da Biblioteca CloudTech Solutions"));
    }

    // GET /documentacao -> endpoints disponiveis na API
    @GetMapping("/documentacao")
    public ResponseEntity<Map<String, List<String>>> documentacao() {
        return ResponseEntity.ok(Map.of("endpoints", List.of(
                "/",
                "/livros",
                "/livros/cadastrar",
                "/livros/alterar/{id}",
                "/livros/{id}",
                "/documentacao")));
    }
}
