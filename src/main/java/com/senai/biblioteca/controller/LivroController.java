package com.senai.biblioteca.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.biblioteca.models.Livro;
import com.senai.biblioteca.service.LivroService;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    // GET /livros -> lista todos os livros do acervo
    @GetMapping
    public ResponseEntity<List<Livro>> listar() {
        return ResponseEntity.ok(livroService.listar());
    }

    // GET /livros/{id} -> consulta um livro pelo id
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        Livro livro = livroService.buscarPorId(id);
        if (livro == null) {
            return naoEncontrado(id);
        }
        return ResponseEntity.ok(livro);
    }

    // POST /livros/cadastrar -> cadastra um novo livro
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody Livro livro) {
        String erro = validar(livro);
        if (erro != null) {
            return ResponseEntity.badRequest().body(Map.of("erro", erro));
        }
        Livro novo = livroService.cadastrar(livro);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    // PUT /livros/alterar/{id} -> altera as informacoes de um livro
    @PutMapping("/alterar/{id}")
    public ResponseEntity<?> alterar(@PathVariable Long id, @RequestBody Livro dados) {
        if (livroService.buscarPorId(id) == null) {
            return naoEncontrado(id);
        }
        String erro = validar(dados);
        if (erro != null) {
            return ResponseEntity.badRequest().body(Map.of("erro", erro));
        }
        return ResponseEntity.ok(livroService.alterar(id, dados));
    }

    private String validar(Livro livro) {
        if (livro.getTitulo() == null || livro.getTitulo().isBlank()) {
            return "O título do livro é obrigatório";
        }
        if (livro.getAutor() == null || livro.getAutor().isBlank()) {
            return "O autor do livro é obrigatório";
        }
        if (!"Disponível".equals(livro.getStatus()) && !"Emprestado".equals(livro.getStatus())) {
            return "O status deve ser Disponível ou Emprestado";
        }
        return null;
    }

    private ResponseEntity<?> naoEncontrado(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", "Livro " + id + " não encontrado"));
    }
}
