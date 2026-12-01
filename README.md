# Biblioteca CloudTech

API REST desenvolvida em Java com Spring Boot para o gerenciamento do acervo de livros da biblioteca da CloudTech Solutions. Pela API é possível consultar os livros, cadastrar novas obras e alterar as informações dos livros existentes.

Projeto da Situação de Aprendizagem de Backend, DevOps e Computação em Nuvem (UniSENAI Campinas).

## Tecnologias

- Java 21
- Spring Boot 4.1.1 (Spring Web MVC)
- Maven
- JUnit 5 e MockMvc
- GitHub Actions (CI)
- Railway (deploy)

## Estrutura

```
biblioteca-cloudtech/
├── src/main/java/com/senai/biblioteca/
│   ├── models/        Livro
│   ├── controller/    HomeController e LivroController
│   └── service/       LivroService (acervo em memória)
├── src/test/java/     testes com JUnit 5 e MockMvc
├── pom.xml
└── .github/workflows/pipeline.yml
```

O acervo fica em memória e a aplicação sobe com três livros de exemplo. Ao reiniciar, os dados voltam ao estado inicial.

## Atributos do livro

| Campo | Descrição |
|-------|-----------|
| id | código de identificação (gerado pela API) |
| titulo | título do livro |
| autor | nome do autor |
| editora | editora responsável pela publicação |
| ano | ano de publicação |
| categoria | categoria do livro |
| status | `Disponível` ou `Emprestado` |

## Endpoints

| Método | Endpoint | Funcionalidade | Retorno |
|--------|----------|----------------|---------|
| GET | `/` | Mensagem de boas-vindas | 200 |
| GET | `/livros` | Lista todos os livros | 200 |
| GET | `/livros/{id}` | Consulta um livro pelo ID | 200 / 404 |
| POST | `/livros/cadastrar` | Cadastra um novo livro | 201 / 400 |
| PUT | `/livros/alterar/{id}` | Atualiza as informações de um livro | 200 / 400 / 404 |
| GET | `/documentacao` | Lista os endpoints da API | 200 |

Exemplo de cadastro (`POST /livros/cadastrar`):

```json
{
  "titulo": "Banco de Dados para Iniciantes",
  "autor": "Maria Souza",
  "editora": "EduTech",
  "ano": 2023,
  "categoria": "Informática",
  "status": "Disponível"
}
```

Título e autor são obrigatórios e o status só aceita `Disponível` ou `Emprestado`. Fora disso a API responde 400.

## Como executar

Pré-requisito: JDK 21 ou superior.

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080` (ou na porta da variável `PORT`).

## Testes

```bash
./mvnw test
```

Os testes com MockMvc cobrem: página inicial (200), listagem (200), cadastro (201), consulta por ID, alteração, ID inexistente (404) e documentação.

## Integração contínua

O workflow `.github/workflows/pipeline.yml` roda a cada push e pull request: baixa o código, configura o Java 21, instala as dependências com Maven, compila, roda os testes e gera o jar como artefato.

## Branches

- `main`: versão estável, publicada na Railway
- `develop`: integração
- `feature/*`: livros, documentacao, testes, pipeline-ci e readme

## Deploy

Publicado na Railway a partir da branch `main`.
