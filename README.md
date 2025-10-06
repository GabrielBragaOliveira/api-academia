# 🏋️‍♂️ API Academia

API REST desenvolvida em **Java 17** com **Spring Boot 3.3.6**, que gerencia o sistema de uma academia.  
A aplicação permite o **cadastro e gerenciamento de alunos, planos, treinos, vínculos e pagamentos**, com regras de negócio validadas e documentação interativa via **Swagger UI**.

---

## 🚀 Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 3.3.6**
- **Spring Web**
- **Spring Data JPA**
- **H2 Database** (banco de dados em memória)
- **Maven** (gerenciador de dependências)
- **SpringDoc OpenAPI** (Swagger UI para documentação da API)

---

## ⚙️ Como Executar o Projeto

### 🔧 Pré-requisitos
- **JDK 17** ou superior instalado  
- **Maven** instalado e configurado nas variáveis de ambiente  

### 🧭 Passos para execução
```bash
# 1. Clonar o repositório
git clone https://github.com/GabrielBragaOliveira/api-academia.git

# 2. Entrar na pasta do projeto
cd api-academia

# 3. Executar o projeto
mvn spring-boot:run
```

### 🌐 Acesso ao Swagger UI
Após a execução, acesse no navegador:

👉 [http://localhost:8084/swagger-ui.html](http://localhost:8084/swagger-ui.html)

---

## 🗂️ Estrutura do Projeto

```
com.senai.gabrielbragaoliveira.apiacademia
│
├── commons        # Classes utilitárias e constantes
├── controller     # Endpoints da aplicação
├── dto            # Objetos de transferência de dados
├── entity         # Entidades do banco de dados
├── enums          # Enums (status, níveis, formas de pagamento etc.)
├── exceptions     # Tratamento de erros personalizados
├── mapper         # Conversão entre entidades e DTOs
├── repository     # Interfaces JPA
└── service        # Regras de negócio e lógica da aplicação
```

---

## 🧩 Endpoints Principais

### 👥 Aluno Controller
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| POST | `/api/v1/alunos/criar` | Cadastra um novo aluno |
| PUT | `/api/v1/alunos/atualizar/{id}` | Atualiza os dados de um aluno |
| GET | `/api/v1/alunos` | Lista todos os alunos |
| GET | `/api/v1/alunos/{id}` | Busca aluno por ID |
| GET | `/api/v1/alunos/cpf/{cpf}` | Busca aluno por CPF |
| DELETE | `/api/v1/alunos/deletar/{id}` | Exclui aluno |

---

### 💪 Treino Controller
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| POST | `/api/v1/treinos/criar` | Cria um treino |
| PUT | `/api/v1/treinos/atualizar/{id}` | Atualiza um treino |
| GET | `/api/v1/treinos` | Lista todos os treinos |
| GET | `/api/v1/treinos/{id}` | Busca treino por ID |
| DELETE | `/api/v1/treinos/deletar/{id}` | Exclui treino |

---

### 📅 Plano Controller
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| POST | `/api/v1/planos/criar` | Cria um plano |
| PUT | `/api/v1/planos/atualizar/{id}` | Atualiza um plano |
| GET | `/api/v1/planos` | Lista todos os planos |
| GET | `/api/v1/planos/{id}` | Busca plano por ID |
| DELETE | `/api/v1/planos/deletar/{id}` | Exclui plano |

---

### 💳 Pagamento Controller
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| POST | `/api/v1/pagamentos/criar` | Registra um pagamento |
| PUT | `/api/v1/pagamentos/atualizar/{id}` | Atualiza um pagamento |
| GET | `/api/v1/pagamentos` | Lista todos os pagamentos |
| GET | `/api/v1/pagamentos/{id}` | Busca pagamento por ID |
| DELETE | `/api/v1/pagamentos/deletar/{id}` | Exclui pagamento |

---

### 🔗 Aluno-Treino-Vínculo Controller
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| POST | `/api/v1/vinculos/associar` | Vincula aluno e treino |
| GET | `/api/v1/vinculos` | Lista vínculos existentes |
| GET | `/api/v1/vinculos/{alunoId}/{treinoId}` | Busca vínculo específico |
| DELETE | `/api/v1/vinculos/remover/{alunoId}/{treinoId}` | Remove vínculo |

---

## 🧠 Ordem Sugerida de Operações

1️⃣ **Cadastrar Plano**
```json
POST /api/v1/planos/criar
{
  "nome": "Plano Mensal",
  "valorMensal": 44.90
}
```

2️⃣ **Cadastrar Treino**
```json
POST /api/v1/treinos/criar
{
  "nome": "Treino do Saitama",
  "descricao": "100 abdominais, 100 flexões, 100 agachamentos e uma corrida de 10 km",
  "nivel": "AVANCADO"
}
```

3️⃣ **Cadastrar Aluno**
```json
POST /api/v1/alunos/criar
{
  "nome": "Saitama",
  "cpf": "709.202.790-07",
  "dataNascimento": "2025-10-04",
  "ativo": true,
  "planoId": 1
}
```
> ⚠️ O CPF deve ser válido e a data de nascimento precisa ser do passado.

4️⃣ **Vincular Treino a Aluno**
```json
POST /api/v1/vinculos/associar
{
  "alunoId": 1,
  "treinoId": 1
}
```

5️⃣ **Registrar Pagamento**
```json
POST /api/v1/pagamentos/criar
{
  "valorPago": 44.90,
  "status": "PAGO",
  "formaPagamento": "DINHEIRO",
  "alunoId": 1
}
```

---

## 🧾 Regras de Negócio

- ✅ **CPF único:** Não é permitido cadastrar dois alunos com o mesmo CPF.  
- ❌ **Exclusão de treino:** Não é permitido excluir treinos vinculados a alunos.  
- 📅 **Data de nascimento:** Deve ser anterior à data atual.  

---

## 🖼️ Prints do Swagger

### 📘 Exemplo da Documentação Swagger UI
![Swagger Print 1](./docs/swagger1.png)
![Swagger Print 2](./docs/swagger2.png)
![Swagger Print 3](./docs/swagger3.png)

---

## 👨‍💻 Autor
**Desenvolvido por Gabriel Braga Oliveira**  

---

## 🧱 Licença
Este projeto é de uso educacional e sem fins comerciais.
