# Sistema de Gestão de Biblioteca (REST API)

Este projeto é uma API RESTful desenvolvida em **Java** com o framework **Spring Boot** para gerenciar as operações de uma biblioteca. O sistema permite o cadastro e gerenciamento de livros, autores, categorias, membros e empréstimos.

🎥 **[Vídeo de Apresentação do Trabalho](https://youtu.be/mPnBSDwcNKU)**

## 🚀 Tecnologias Utilizadas

O projeto foi construído utilizando as seguintes tecnologias e bibliotecas:

* **Java 21**
* **Spring Boot (3.x)**
  * Spring Web (MVC)
  * Spring Data JPA
  * Spring Validation
* **Banco de Dados:**
  * **H2 Database** (para ambiente de desenvolvimento/testes)
  * **MySQL** (para ambiente de produção)
* **Lombok** (para reduzir o código boilerplate - getters, setters, construtores, etc.)
* **Maven** (gerenciamento de dependências e build)

## 🏛️ Estrutura e Entidades do Domínio

O sistema é focado em cinco entidades principais:

* 📖 **Livro**: Informações sobre os livros disponíveis na biblioteca.
* ✍️ **Autor**: Responsáveis por escrever os livros.
* 🏷️ **Categoria**: Classificação literária dos livros.
* 👤 **Membro**: Usuários cadastrados na biblioteca que podem realizar empréstimos.
* 🔄 **Empréstimo**: Registro das operações de empréstimo de livros realizadas pelos membros, controlando datas de retirada e devolução.

## 🛠️ Como Executar o Projeto

### Pré-requisitos

* **Java 21** instalado
* **(Opcional)** MySQL Server rodando localmente (caso queira testar com banco de dados real em vez do H2 em memória).

### Passos para rodar localmente

1. Clone o repositório ou faça o download do código-fonte.
2. Abra o terminal na pasta raiz do projeto.
3. Execute o comando usando o Maven Wrapper para baixar as dependências e iniciar a aplicação:

    **No Windows:**

    ```bash
    .\mvnw spring-boot:run
    ```

    **No Linux/macOS:**

    ```bash
    ./mvnw spring-boot:run
    ```

4. A aplicação estará rodando na porta `8080` por padrão (`http://localhost:8080`).

## 🧪 Testando a API (Postman)

O repositório já inclui coleções prontas para facilitar o teste dos endpoints no Postman:

* **`Colecao_Postman_Biblioteca.json`**: Contém a coleção completa com as requisições (GET, POST, PUT, DELETE) para os controllers de Categoria, Membro, Livro, Autor e Empréstimo.
* **`payloads_postman.json`**: Contém exemplos de corpo de requisição (JSON) utilizados na criação ou atualização de recursos.

Para utilizar, basta importar o arquivo `.json` da coleção no seu Postman.

## 📝 Licença

Este projeto foi desenvolvido com fins acadêmicos e educacionais.
