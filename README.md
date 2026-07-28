# Documentação de Especificação de Requisitos de Software (SRS)

## Sistema de Gestão de Almoxarifado

**Versão:** 1.0.0  
**Data:** 2026-07-28  
**Autor:** Murilo Dovigo Bastos

---

## 1. Introdução

### 1.1 Propósito

Este documento tem como objetivo descrever os requisitos do sistema de gestão de almoxarifado, permitindo o controle de entrada e saída de produtos, o gerenciamento de estoque mínimo e o registro de movimentações com rastreabilidade.

### 1.2 Escopo

O sistema permitirá:

- cadastrar produtos;
- controlar entradas e saídas de materiais;
- exibir e gerenciar o estoque;
- emitir alertas de estoque mínimo;
- registrar histórico de movimentações;
- fornecer autenticação de usuários.

### 1.3 Visão Geral do Documento

Este documento está organizado em:

- introdução e contexto do sistema;
- requisitos funcionais e não funcionais;
- modelagem de dados;
- interfaces principais;
- critérios de testes e infraestrutura.

---

## 2. Descrição Geral do Sistema

### 2.1 Perspectiva do Sistema

O sistema será uma aplicação web, com interface de usuário para autenticação, cadastro de produtos, gestão de estoque e consultas de histórico. A solução deverá operar com persistência em banco de dados relacional.

### 2.2 Funções do Sistema

O sistema deve:

- permitir o cadastro, edição e exclusão de produtos;
- controlar a quantidade em estoque;
- registrar movimentações de entrada e saída;
- alertar quando o estoque estiver abaixo do mínimo;
- disponibilizar login e logout para usuários.

### 2.3 Classes de Usuários

| Usuário | Descrição |
| ------- | --------- |
| Administrador | Gerencia usuários, produtos e estoque |
| Almoxarife | Realiza cadastro e controle de movimentações |
| Usuário comum | Acessa o sistema para consulta e operações básicas |

---

## 3. Requisitos do Sistema

### 3.1 Requisitos Funcionais

#### RF-001: Autenticação de Usuários

**Descrição:** Permitir que o usuário faça login no sistema.

- **Prioridade:** Alta
- **Critérios de Aceitação:**
  - [ ] O sistema deve solicitar usuário e senha.
  - [ ] Em caso de falha, deve informar o motivo.
  - [ ] Em caso de sucesso, o sistema deve redirecionar para a interface principal.

#### RF-002: Cadastro de Produto

**Descrição:** Permitir o cadastro de novos produtos.

- **Prioridade:** Alta
- **Critérios de Aceitação:**
  - [ ] O sistema deve permitir inserir nome, categoria, preço, quantidade e estoque mínimo.
  - [ ] Deve validar campos obrigatórios.
  - [ ] Deve armazenar o produto no banco de dados.

#### RF-003: Edição de Produto

**Descrição:** Permitir a alteração de dados de produtos já cadastrados.

- **Prioridade:** Alta
- **Critérios de Aceitação:**
  - [ ] O sistema deve localizar o produto pelo identificador.
  - [ ] Deve permitir alteração de campos relevantes.
  - [ ] Deve atualizar o registro no banco de dados.

#### RF-004: Exclusão de Produto

**Descrição:** Permitir a remoção de produtos cadastrados.

- **Prioridade:** Média
- **Critérios de Aceitação:**
  - [ ] O sistema deve solicitar confirmação antes da exclusão.
  - [ ] O produto removido não deve permanecer no cadastro.

#### RF-005: Gestão de Estoque

**Descrição:** Permitir movimentações de entrada e saída de produtos.

- **Prioridade:** Alta
- **Critérios de Aceitação:**
  - [ ] O usuário deve escolher o produto e o tipo de movimentação.
  - [ ] Deve informar a data da operação.
  - [ ] Deve atualizar automaticamente o estoque após a movimentação.

#### RF-006: Alerta de Estoque Mínimo

**Descrição:** Emitir alerta quando uma saída reduzir o estoque abaixo do mínimo configurado.

- **Prioridade:** Alta
- **Critérios de Aceitação:**
  - [ ] O sistema deve verificar o estoque após cada saída.
  - [ ] Deve exibir alerta visual quando o limite for ultrapassado.

#### RF-007: Histórico de Movimentações

**Descrição:** Registrar todas as movimentações realizadas.

- **Prioridade:** Alta
- **Critérios de Aceitação:**
  - [ ] Cada movimentação deve armazenar produto, tipo, quantidade, data e responsável.
  - [ ] O usuário deve conseguir consultar o histórico.

#### RF-008: Busca de Produtos

**Descrição:** Permitir busca de produtos cadastrados.

- **Prioridade:** Média
- **Critérios de Aceitação:**
  - [ ] O usuário deve inserir um termo de busca.
  - [ ] A listagem deve ser atualizada conforme o critério informado.

### 3.2 Requisitos Não Funcionais

#### RNF-001: Usabilidade

**Descrição:** A interface deve ser intuitiva e de fácil utilização.

#### RNF-002: Desempenho

**Descrição:** O sistema deve responder de forma ágil durante cadastros, buscas e movimentações.

#### RNF-003: Confiabilidade

**Descrição:** Os dados devem ser validados antes de serem salvos no banco de dados.

#### RNF-004: Segurança

**Descrição:** O acesso ao sistema deve ser controlado por autenticação.

---

## 4. Regras de Negócio

| Regra de Negócio | Descrição |
| ---------------- | --------- |
| RN-001 | A quantidade em estoque não pode ser negativa. |
| RN-002 | O preço do produto não pode ser negativo. |
| RN-003 | O nome do produto é obrigatório. |
| RN-004 | O estoque mínimo deve ser maior ou igual a zero. |
| RN-005 | Toda movimentação deve ser registrada no histórico. |
| RN-006 | A saída de estoque só pode ocorrer se houver saldo suficiente. |

---

## 5. Modelagem de Dados

### 5.1 Conceitos Principais

As principais entidades do sistema são:

- Usuário
- Produto
- Categoria
- Movimentação
- Estoque

### 5.2 Diagrama Entidade-Relacionamento (DER)

```mermaid
erDiagram
    USUARIO ||--o{ MOVIMENTACAO : realiza
    PRODUTO ||--o{ MOVIMENTACAO : possui
    CATEGORIA ||--o{ PRODUTO : classifica
    PRODUTO ||--|| ESTOQUE : controla

    USUARIO {
        int id PK
        string nome
        string login
        string senha
        string perfil
    }

    PRODUTO {
        int id PK
        string nome
        int categoria_id FK
        decimal preco
        int estoque_minimo
    }

    CATEGORIA {
        int id PK
        string nome
    }

    ESTOQUE {
        int id PK
        int produto_id FK
        int quantidade
    }

    MOVIMENTACAO {
        int id PK
        int produto_id FK
        int usuario_id FK
        string tipo
        int quantidade
        date data
        string descricao
    }
```

### 5.3 Estrutura de Dados Sugerida

| Tabela | Descrição |
| ------ | --------- |
| usuarios | Armazena os dados dos usuários autenticados |
| categorias | Armazena as categorias dos produtos |
| produtos | Armazena informações principais dos produtos |
| estoque | Registra o saldo atual de cada produto |
| movimentacoes | Registra as entradas e saídas realizadas |

---

## 6. Interfaces Principais

### 6.1 Tela de Autenticação

- Campos de login e senha;
- mensagem de erro em caso de falha;
- redirecionamento para a tela principal após autenticação.

### 6.2 Tela Principal

- exibição do nome do usuário logado;
- opções para logout;
- acesso às telas de cadastro e gestão de estoque.

### 6.3 Tela de Cadastro de Produto

- listagem de produtos em tabela;
- campo de busca;
- formulário de cadastro/edição/exclusão.

### 6.4 Tela de Gestão de Estoque

- seleção de produto;
- escolha entre entrada e saída;
- inserção da data da movimentação;
- alerta automático para estoque abaixo do mínimo.

---

## 7. Casos de Teste

| Requisito | Cenário | Resultado Esperado |
| --------- | ------- | ------------------ |
| Login | Usuário com credenciais válidas | Login realizado com sucesso |
| Login | Usuário com credenciais inválidas | Mensagem de erro exibida |
| Cadastro | Cadastro de produto com dados válidos | Produto salvo no sistema |
| Cadastro | Cadastro com campo obrigatório vazio | Alerta de validação |
| Estoque | Saída maior que o saldo | Alerta de estoque insuficiente |
| Histórico | Registrar entrada e saída | Movimentação incluída no histórico |

---

## 8. Requisitos de Infraestrutura

| Item | Descrição |
| ---- | --------- |
| SGBD | PostgreSQL |
| Linguagem de Programação | Springboot |
| Sistema Operacional | Windows 10/11 ou Linux Ubuntu |
| Ambiente de Desenvolvimento | Navegador web moderno e servidor local |

---

## 9. Considerações Finais

Este projeto tem como finalidade oferecer uma solução prática para o controle de estoque em almoxarifado, com foco em organização, rastreabilidade e segurança das operações.
