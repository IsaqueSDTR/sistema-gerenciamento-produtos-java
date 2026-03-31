# 📦 Sistema de Gerenciamento de Produtos (Java CRUD)

[![Java](https://img.shields.io/badge/Java-17%2B-orange)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

Este é um sistema de gerenciamento de inventário completo, desenvolvido para consolidar conceitos avançados de Programação Orientada a Objetos (POO) e persistência de dados. O projeto permite o controle total de produtos e categorias através de uma interface amigável baseada em `JOptionPane`.

## 📺 Demonstração

Aqui você pode ver o sistema em operação, desde a navegação no menu até a persistência no banco de dados:

![Demonstração do Sistema](img/gif.gif)

*Figura 1: Fluxo de cadastro e consulta de produtos.*

![Menu de Opções](img/img.jpeg)

*Figura 2: Opções do menu.*

## 🏗️ Arquitetura e Padrões de Projeto

O projeto foi construído utilizando uma arquitetura em camadas para garantir o **desacoplamento** e a **facilidade de manutenção**:

- **Model:** Classes de entidade (`Produto`, `Categoria`) com encapsulamento e regras de `equals/hashCode`.
- **Repository (DAO):** Camada de persistência utilizando JDBC puro, com foco em performance e segurança.
- **Service:** Camada de regras de negócio e validações customizadas.
- **Controller:** Orquestrador que processa as entradas da View e aciona os serviços necessários.
- **View:** Interface de usuário utilizando a biblioteca Swing.



## 🛠️ Tecnologias e Ferramentas

- **Java Development Kit (JDK) 17**
- **MySQL Connector/J:** Driver para integração com banco de dados.
- **Dotenv-Java:** Gerenciamento de variáveis de ambiente para proteção de credenciais.
- **Maven:** Gestão de dependências e automação de build.

## 🛡️ Destaques de Implementação

- **Segurança:** Implementação de `PreparedStatement` em todas as queries para impedir ataques de **SQL Injection**.
- **Segurança de Dados:** Uso de arquivos `.env` para que senhas de banco de dados nunca sejam expostas no código-fonte.
- **Resiliência:** Sistema de exceções personalizadas (`DatabaseConnectionException`, `ProdutoInvalidoException`) para um feedback preciso ao usuário.
- **Clean Code:** Métodos de normalização de dados e validações centralizadas na camada de Service.

## ⚙️ Como Executar o Projeto

1. **Pré-requisitos:** Ter o Java 17 e o MySQL instalados.
2. **Banco de Dados:** Execute o script SQL presente na pasta `/sql/script.sql` para criar a estrutura necessária.
3. **Configuração:**
    - Renomeie o arquivo `.env.example` para `.env`.
    - Insira sua URL de conexão, usuário e senha do MySQL.
4. **Execução:** Compile o projeto via Maven ou sua IDE de preferência e execute a classe `br.com.JavaProductManagementSystem.produtos.ProdutoApplication`.

---


## 🚀 Roadmap de Evolução (Próximos Passos)

O projeto está sendo preparado para uma transição de arquitetura Monolítica Desktop para uma arquitetura **Client-Server**:

### Fase 1: Backend & API Rest
- [ ] **Migração para Spring Boot:** Transformar o core do sistema em uma API RESTful.
- [ ] **Persistência com Spring Data JPA:** Evoluir o JDBC puro para uma camada de abstração ORM (Hibernate).
- [ ] **Documentação com Swagger (OpenAPI):** Criar uma documentação interativa para que a API possa ser consumida facilmente.
- [ ] **Segurança com JWT:** Implementar autenticação baseada em tokens para proteger os endpoints da API.

### Fase 2: Frontend & Experiência do Usuário
- [ ] **Desenvolvimento Web:** Desenvolvimento de SPA (Single Page Application) com **Angular** e **Tailwind CSS** para estilização moderna.
- [ ] **Consumo de API:** Integrar o frontend com o novo backend via Axios/Fetch API.
- [ ] **Dashboard de Indicadores:** Adicionar gráficos de estoque e categorias mais vendidas.

---
Desenvolvido como parte dos estudos de desenvolvimento de software. Conecte-se comigo no [LinkedIn](www.linkedin.com/in/isaquesdutra)!