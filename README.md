# Java Bank

*A Java study project built to practice programming logic, control structures, and Object-Oriented Programming (OOP), simulating a simple console-based banking system.*


Projeto de estudos em Java desenvolvido para treinar lógica de programação, estruturas de controle e Programação Orientada a Objetos (POO), simulando um sistema bancário simples via console.


---

## English

### About the project

**Java Bank** is a console application that simulates basic bank account operations: balance inquiry, deposit, and withdrawal. This project was built as a hands-on exercise to consolidate core Java concepts, such as:

- Loop structures (`do-while`)
- Conditional structures (`switch-case`)
- Input handling with `Scanner`
- Encapsulation and Object-Oriented Programming
- Output formatting (`printf`, `String.format`)

### Features

- **Check balance** — displays the current account balance, formatted to 2 decimal places.
- **Deposit** — adds an amount to the balance, with validation for invalid values (less than or equal to zero).
- **Withdraw** — subtracts an amount from the balance, with validation for invalid values and insufficient funds.
- **Exit** — closes the application.

### Project structure

```
├── App.java      # Main class, responsible for the user interface and menu
└── Conta.java    # Class representing the bank account and its business logic
```

### How to run

1. Make sure you have the **JDK** installed (version 8 or higher).
2. Compile the files:
   ```bash
   javac App.java Conta.java
   ```
3. Run the application:
   ```bash
   java App
   ```

### Key takeaways

- The difference between instance variables and local variables, and how it affects state persistence across method calls.
- Care needed when instantiating objects inside loops (avoiding recreating objects that need to preserve state).
- Best practices with `Scanner`: use a single instance per application, avoiding improper closures of `System.in`.
- Separation of concerns: the user interface lives in `main`, while business logic lives in the `Conta` class.

### Technologies

- Java (JDK 8+)

### Author

**Sergio Felipe Santos Monich**
[GitHub](https://github.com/SergioMonich) · [LinkedIn](https://linkedin.com/in/sergiomonich)


---

## Português

### Sobre o projeto

O **Java Bank** é uma aplicação de console que simula operações básicas de uma conta bancária: consulta de saldo, depósito e saque. O projeto foi criado como exercício prático para consolidar conceitos fundamentais de Java, como:

- Estruturas de repetição (`do-while`)
- Estruturas condicionais (`switch-case`)
- Leitura de dados via `Scanner`
- Encapsulamento e Programação Orientada a Objetos
- Formatação de saída (`printf`, `String.format`)

### Funcionalidades

- **Consultar saldo** — exibe o saldo atual da conta, formatado com 2 casas decimais.
- **Depositar** — adiciona um valor ao saldo, com validação de valores inválidos (menores ou iguais a zero).
- **Sacar** — remove um valor do saldo, com validação de valor inválido e saldo insuficiente.
- **Sair** — encerra a aplicação.

### Estrutura do projeto

```
├── App.java      # Classe principal, responsável pela interface e menu do usuário
└── Conta.java    # Classe que representa a conta bancária e sua lógica de negócio
```

### Como executar

1. Certifique-se de ter o **JDK** instalado (versão 8 ou superior).
2. Compile os arquivos:
   ```bash
   javac App.java Conta.java
   ```
3. Execute a aplicação:
   ```bash
   java App
   ```

### Principais aprendizados

- Diferença entre variáveis de instância e variáveis locais, e como isso afeta a persistência de estado entre chamadas de método.
- Cuidado ao instanciar objetos dentro de loops (evitar recriar objetos que precisam manter estado).
- Boas práticas com `Scanner`: usar uma única instância por aplicação, evitando fechamentos indevidos do `System.in`.
- Separação de responsabilidades: a interface com o usuário fica na `main`, enquanto a lógica de negócio fica na classe `Conta`.

### Tecnologias

- Java (JDK 8+)

### Autor

**Sergio Felipe Santos Monich**
[GitHub](https://github.com/SergioMonich) · [LinkedIn](https://linkedin.com/in/sergiomonich)

