package com.senai.biblioteca.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.senai.biblioteca.models.Livro;

@Service
public class LivroService {

    private final List<Livro> livros = new ArrayList<>();
    private long proximoId = 1;

    public LivroService() {
        // acervo inicial de exemplo
        cadastrar(new Livro(null, "Introdução à Programação", "João Silva", "Tech Books", 2022, "Tecnologia", "Disponível"));
        cadastrar(new Livro(null, "Redes de Computadores", "Carlos Mendes", "Net Books", 2021, "Redes", "Disponível"));
        cadastrar(new Livro(null, "Engenharia de Software", "Ana Lima", "EduTech", 2020, "Tecnologia", "Emprestado"));
    }

    public List<Livro> listar() {
        return livros;
    }

    public Livro buscarPorId(Long id) {
        for (Livro l : livros) {
            if (l.getId().equals(id)) {
                return l;
            }
        }
        return null;
    }

    public Livro cadastrar(Livro livro) {
        livro.setId(proximoId++);
        livros.add(livro);
        return livro;
    }

    public Livro alterar(Long id, Livro dados) {
        Livro livro = buscarPorId(id);
        if (livro == null) {
            return null;
        }
        livro.setTitulo(dados.getTitulo());
        livro.setAutor(dados.getAutor());
        livro.setEditora(dados.getEditora());
        livro.setAno(dados.getAno());
        livro.setCategoria(dados.getCategoria());
        livro.setStatus(dados.getStatus());
        return livro;
    }
}
