# 🏋️ Academia - Sistema de Gerenciamento

API RESTful poliglota desenvolvida com **Spring Boot** para gerenciar alunos, treinos, instrutores e planos de uma rede de academias. O sistema utiliza três bancos de dados distintos: **H2** (relacional), **MongoDB** (documentos) e **Redis** (cache).

---

## 📋 Sobre o Projeto

O sistema permite cadastrar e gerenciar:
- **Alunos** e seus **Planos** (H2)
- **Instrutores** e **Treinos** (H2)
- **Avaliações Físicas** dos alunos (MongoDB)
- **Tokens de Acesso** temporários para a catraca (Redis)

---

## 🛠️ Tecnologias Utilizadas

- Java 17
- Spring Boot 3.5.15
- Maven
- Spring Data JPA + H2 Database
- Spring Data MongoDB
- Spring Data Redis
- Spring Boot Actuator
- Lombok

---

## ✅ Pré-requisitos

Antes de rodar o projeto, certifique-se de ter instalado:

- Java 17
- Maven
- MongoDB Community Server rodando na porta `27017`
- Redis rodando na porta `6379`

### Iniciando o MongoDB
Certifique-se de que o serviço do MongoDB está ativo. No Windows:
```powershell
net start MongoDB
```

### Iniciando o Redis
```powershell
& "C:\Program Files\Redis\redis-server.exe"
```

---

## ▶️ Como Rodar o Projeto

**1. Clone o repositório:**
```bash
git clone https://github.com/LarissaS10/Academia-Gerenciamento-Projeto-TP3.git
```

**2. Acesse a pasta do projeto:**
```bash
cd Academia-Gerenciamento-Projeto-TP3
```

**3. Execute a aplicação:**
```bash
./mvnw spring-boot:run
```

> A aplicação sobe na porta `8080` e já insere dados iniciais automaticamente.

---

## 🗄️ Banco de Dados H2 (Console)

Para visualizar o banco relacional em memória, acesse:
http://localhost:8080/h2-console

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:academia` |
| User | `sa` |
| Password | (vazio) |

---

## 🔗 Endpoints Disponíveis

### 👤 Alunos
| Método | Rota | Descrição |
|---|---|---|
| POST | `/alunos` | Cadastrar novo aluno |
| GET | `/alunos/ativos` | Listar alunos ativos |

### 🏃 Treinos
| Método | Rota | Descrição |
|---|---|---|
| POST | `/treinos` | Cadastrar novo treino |

### 🏆 Ranking
| Método | Rota | Descrição |
|---|---|---|
| GET | `/ranking` | Ranking de alunos por treinos concluídos |

### 📋 Avaliações Físicas (MongoDB)
| Método | Rota | Descrição |
|---|---|---|
| POST | `/avaliacoes` | Cadastrar nova avaliação física |
| GET | `/avaliacoes/aluno/{alunoId}` | Listar avaliações de um aluno |

### 🚪 Catraca (Redis)
| Método | Rota | Descrição |
|---|---|---|
| POST | `/catraca/token/{alunoId}` | Gerar token de acesso (válido por 5 minutos) |
| GET | `/catraca/validar/{alunoId}?token=` | Validar token na catraca |

### ❤️ Actuator
| Método | Rota | Descrição |
|---|---|---|
| GET | `/actuator/health` | Verificar saúde da aplicação |
