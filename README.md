# 🐟 CRUD Peixes — Spring Boot + Thymeleaf

Projeto de **CRUD completo** utilizando **Spring Boot**, **Spring Data JPA**, **Thymeleaf** e banco de dados **H2 em memória**.
Permite criar, listar, editar e deletar peixes com interface web simples.

---

# 🚀 Tecnologias utilizadas

* Java
* Spring Boot
* Spring Web (Spring MVC)
* Spring Data JPA
* Thymeleaf
* H2 Database (in-memory)
* Hibernate

---

# 📦 Estrutura do Projeto

```
quartospring/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/quartospring/
│   │   │
│   │   │── controller/
│   │   │     └── PeixeController.java
│   │   │
│   │   │── entity/
│   │   │     └── Peixe.java
│   │   │
│   │   │── repository/
│   │   │     └── PeixeRepository.java
│   │   │
│   │   │── service/
│   │   │     └── PeixeService.java
│   │   │
│   │   │── QuartospringApplication.java
│   │
│   │   ├── resources/
│   │   │
│   │   │── templates/
│   │   │     └── peixes/
│   │   │           ├── index.html
│   │   │           └── editar.html
│   │   │
│   │   │── static/
│   │   │     └── css/
│   │   │           └── style.css
│   │   │
│   │   │── application.properties
│
├── pom.xml
└── README.md
```

---

# 🧠 Arquitetura

O projeto segue o padrão **MVC (Model-View-Controller)**:

```
Controller → recebe requisições HTTP
Service → regras de negócio
Repository → acesso ao banco (JPA)
Entity → modelo de dados
View (Thymeleaf) → interface HTML
```

---

# ⚙️ Funcionalidades

✅ Criar peixe
✅ Listar peixes
✅ Editar peixe
✅ Deletar peixe
✅ Banco em memória com H2
✅ Interface com Thymeleaf
✅ CRUD REST-like com métodos HTTP (GET, POST, PUT, DELETE)

---

# 🌐 Rotas da aplicação

| Método | Rota           | Descrição             |
| ------ | -------------- | --------------------- |
| GET    | `/peixes`      | Lista todos os peixes |
| POST   | `/peixes`      | Cria novo peixe       |
| GET    | `/peixes/{id}` | Formulário de edição  |
| PUT    | `/peixes/{id}` | Atualiza peixe        |
| DELETE | `/peixes/{id}` | Remove peixe          |

---

# 🗄️ Banco H2 (console)

Acesse:

```
http://localhost:8080/h2-console
```

### JDBC URL:

```
jdbc:h2:file:./data
```

---

# ▶️ Como rodar o projeto

## 1 — Clonar repositório

```
git clone <repo-url>
```

## 2 — Entrar na pasta

```
cd quartospring
```

## 3 — Rodar aplicação

```
mvn spring-boot:run
```

ou pela IDE.

---

# 🧪 Acessar sistema

```
http://localhost:8080/peixes
```

---

# 👨‍💻 Autor

Projeto para estudo de Spring Boot, JPA e Thymeleaf.
