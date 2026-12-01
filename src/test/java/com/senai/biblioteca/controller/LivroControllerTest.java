package com.senai.biblioteca.controller;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.jayway.jsonpath.JsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class LivroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private static final String NOVO_LIVRO = """
            {
              "titulo": "Banco de Dados para Iniciantes",
              "autor": "Maria Souza",
              "editora": "EduTech",
              "ano": 2023,
              "categoria": "Informática",
              "status": "Disponível"
            }
            """;

    private Integer cadastrarLivro() throws Exception {
        MvcResult resultado = mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO_LIVRO))
                .andExpect(status().isCreated())
                .andReturn();
        return JsonPath.read(resultado.getResponse().getContentAsString(), "$.id");
    }

    // 2. listagem de livros
    @Test
    void deveListarLivrosComStatus200() throws Exception {
        mockMvc.perform(get("/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(1)))
                .andExpect(jsonPath("$[0].titulo").exists());
    }

    // 3. cadastro
    @Test
    void deveCadastrarLivroERetornar201() throws Exception {
        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO_LIVRO))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados para Iniciantes"))
                .andExpect(jsonPath("$.autor").value("Maria Souza"))
                .andExpect(jsonPath("$.ano").value(2023))
                .andExpect(jsonPath("$.status").value("Disponível"));
    }

    // 4. consulta por id
    @Test
    void deveConsultarLivroPorId() throws Exception {
        Integer id = cadastrarLivro();

        mockMvc.perform(get("/livros/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.titulo").value("Banco de Dados para Iniciantes"))
                .andExpect(jsonPath("$.editora").value("EduTech"));
    }

    // 5. atualizacao
    @Test
    void deveAlterarInformacoesDoLivro() throws Exception {
        Integer id = cadastrarLivro();
        String alteracao = """
                {
                  "titulo": "Banco de Dados Essencial",
                  "autor": "Maria Souza",
                  "editora": "EduTech",
                  "ano": 2024,
                  "categoria": "Banco de Dados",
                  "status": "Emprestado"
                }
                """;

        mockMvc.perform(put("/livros/alterar/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(alteracao))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados Essencial"))
                .andExpect(jsonPath("$.ano").value(2024))
                .andExpect(jsonPath("$.categoria").value("Banco de Dados"))
                .andExpect(jsonPath("$.status").value("Emprestado"));

        // confere se a alteracao ficou salva
        mockMvc.perform(get("/livros/" + id))
                .andExpect(jsonPath("$.titulo").value("Banco de Dados Essencial"));
    }

    // 6. livro inexistente
    @Test
    void deveRetornar404ParaLivroInexistente() throws Exception {
        mockMvc.perform(get("/livros/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveRetornar404AoAlterarLivroInexistente() throws Exception {
        mockMvc.perform(put("/livros/alterar/9999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO_LIVRO))
                .andExpect(status().isNotFound());
    }

    @Test
    void naoDeveCadastrarLivroComStatusInvalido() throws Exception {
        String json = """
                { "titulo": "Livro X", "autor": "Fulano", "editora": "Y", "ano": 2020,
                  "categoria": "Z", "status": "Perdido" }
                """;

        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }
}
