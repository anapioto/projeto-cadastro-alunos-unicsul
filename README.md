# 🌳 Sistema de Cadastro de Alunos com Árvore Binária

> Projeto acadêmico da UNICSUL para a disciplina de Estrutura de Dados.

![Status do Projeto](https://img.shields.io/badge/Status-Concluído-brightgreen)

Um sistema simples e funcional desenvolvido em Java para gerenciar o cadastro de alunos em diferentes campus de uma universidade, utilizando uma **Árvore Binária de Busca (BST)** para garantir a performance e a ordenação dos dados.

---

### ✨ Funcionalidades

O programa oferece uma interface gráfica interativa através de `JOptionPane` com as seguintes opções:

* **1. Cadastrar Novo Aluno:**
    * Permite a inserção de um novo aluno em um campus específico.
    * Realiza uma verificação global para impedir o cadastro de alunos com o mesmo nome em qualquer um dos campus.

* **2. Localizar Aluno:**
    * Busca por um aluno em todas as árvores (todos os campus) e informa sua localização.

* **3. Listar Alunos por Campus:**
    * Exibe uma lista com todos os alunos de um campus selecionado.
    * A listagem é sempre apresentada em **ordem alfabética**, graças à travessia *em-ordem* da Árvore Binária.

---

### 🚀 Tecnologias Utilizadas

* **Java:** Linguagem principal do projeto.
* **Java Swing (`JOptionPane`):** Para a criação das telas e interações com o usuário de forma simples e direta.
* **Estrutura de Dados:** O coração do projeto é a **Árvore Binária de Busca**, implementada do zero para gerenciar os dados dos alunos.

---

### ⚙️ Como Executar

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/anapioto/projeto-cadastro-alunos-unicsul.git](https://github.com/anapioto/projeto-cadastro-alunos-unicsul.git)
    ```
2.  **Navegue até a pasta do projeto.**
3.  **Compile o arquivo `.java`:**
    ```bash
    javac SistemaUnicsul.java
    ```
4.  **Execute o programa:**
    ```bash
    java SistemaUnicsul
    ```

---

### 📄 Estrutura do Código

O projeto foi desenvolvido em um **arquivo único (`SistemaUnicsul.java`)** para simplificar a compilação e execução. A estrutura interna contém:
* Classes aninhadas (`static class`) para `Aluno` e `No` da árvore.
* A lógica da Árvore Binária (inserir, buscar, percorrer).
* O método `main`, que gerencia um `Map` para associar cada campus à sua própria árvore e controla o menu principal em um loop.

---
### Autores

Desenvolvido por:

* **Ana Pioto** - [@anapioto](https://github.com/anapioto/anapioto)
* **Nome do Colega** - [@CaueLinhares](https://github.com/CaueLinhares)

---
Desenvolvido por **Ana Pioto e Cauê Linhares**.
