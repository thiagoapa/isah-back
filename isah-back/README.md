# 🏺 Ateliê Cerâmica Isah — Backend API

API REST desenvolvida em **Spring Boot** para gerenciamento do Ateliê Cerâmica Isah, localizado em João Pessoa/PB.  
O sistema gerencia turmas regulares, alunos, matrículas, oficinas e inscrições.

---

## 🛠️ Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Spring Boot | 3.5.10 |
| Spring Data JPA | — |
| H2 Database | — |
| Lombok | — |
| SpringDoc OpenAPI (Swagger) | 2.8.6 |
| Maven | — |

---

## 📦 Entidades do Sistema

### `Aluno`
Cadastro de alunos do ateliê.  
Campos: `nome`, `email`, `telefone`, `dataNascimento`, `status` (ATIVO / INATIVO / LISTA_ESPERA), `observacoes`.

### `Turma`
Turmas regulares semanais ou quinzenais.  
Campos: `nome`, `modalidade` (SEMANAL / QUINZENAL), `diaSemana`, `horarioInicio`, `horarioTermino`, `valorPix`, `valorCartao`, `vagasTotais`, `vagasDisponiveis`, `ativa`.

> Exemplos de turmas reais: Terça 14h–16h30 · Quinta manhã 9h–11h30 · Sábado quinzenal 10h–12h30

### `Matricula`
Relaciona um `Aluno` com uma `Turma`.  
Campos: `aluno`, `turma`, `dataMatricula`, `status` (ATIVA / CANCELADA / PAUSADA), `formaPagamento` (PIX / CARTAO), `observacoes`.

### `Oficina`
Eventos pontuais de cerâmica (Cerâmica ao Vinho, Kit Café da Manhã, etc).  
Campos: `nome`, `descricao`, `tipo`, `valorPix`, `dataRealizacao`, `horarioInicio`, `horarioTermino`, `vagasTotais`, `vagasDisponiveis`, `prazoRetiradaDias`, `ativa`.

> Tipos disponíveis: `CERAMICA_AO_VINHO` · `KIT_CAFE_MANHA` · `KIT_CAFE_TARDE` · `AULA_AVULSA` · `EVENTO_PRIVADO`

### `InscricaoOficina`
Inscrição de participantes (alunos ou externos) em oficinas.  
Campos: `oficina`, `aluno` *(opcional)*, `nomeParticipante`, `telefoneParticipante`, `status` (CONFIRMADA / CANCELADA / LISTA_ESPERA), `pagamentoConfirmado`, `dataRetiradaPrevista`, `pecasRetiradas`.

---

## 🚀 Como rodar o projeto

### Pré-requisitos
- Java 21+
- Maven 3.8+

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/SEU_USUARIO/isah-back.git
cd isah-back

# 2. Execute o projeto
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`

---

## 📋 Endpoints da API

Todos os recursos seguem o padrão REST com os verbos `GET`, `POST`, `PUT`, `DELETE`.

| Recurso | Endpoint base |
|---|---|
| Turmas | `/turmas` |
| Alunos | `/alunos` |
| Matrículas | `/matriculas` |
| Oficinas | `/oficinas` |
| Inscrições em Oficinas | `/inscricoes-oficina` |

### Exemplos

```
GET    /alunos           → lista todos os alunos
GET    /alunos/{id}      → busca aluno por ID
POST   /alunos           → cria novo aluno
PUT    /alunos/{id}      → atualiza aluno
DELETE /alunos/{id}      → remove aluno
```

*(O mesmo padrão se aplica a todos os demais recursos)*

---

## 📖 Documentação interativa (Swagger)

Com a aplicação rodando, acesse:

```
http://localhost:8080/swagger-ui.html
```

---

## 🗄️ Console do banco de dados (H2)

```
http://localhost:8080/h2
```

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:file:~/isahback` |
| Username | `sa` |
| Password | *(vazio)* |

---

## 🗂️ Estrutura do projeto

```
src/
└── main/
    └── java/br/uniesp/si/isahback/
        ├── IsahbackApplication.java
        ├── controller/
        │   ├── AlunoController.java
        │   ├── TurmaController.java
        │   ├── MatriculaController.java
        │   ├── OficinaController.java
        │   └── InscricaoOficinaController.java
        ├── service/
        │   ├── AlunoService.java
        │   ├── TurmaService.java
        │   ├── MatriculaService.java
        │   ├── OficinaService.java
        │   └── InscricaoOficinaService.java
        ├── repository/
        │   ├── AlunoRepository.java
        │   ├── TurmaRepository.java
        │   ├── MatriculaRepository.java
        │   ├── OficinaRepository.java
        │   └── InscricaoOficinaRepository.java
        └── model/
            ├── Aluno.java
            ├── Turma.java
            ├── Matricula.java
            ├── Oficina.java
            └── InscricaoOficina.java
```

---

## 👨‍💻 Autor

Desenvolvido por **Thiago** — Sistemas de Informação · UNIESP  
Projeto real aplicado ao negócio: **Ateliê Cerâmica Isah** — João Pessoa/PB
