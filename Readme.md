# 🏦 Sistema Bancário S - Desafio DIO

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![DIO](https://img.shields.io/badge/DIO-Desafio-blue?style=for-the-badge)

Um sistema bancário via console (CLI) robusto e interativo desenvolvido em **Java**. Este projeto foi criado como parte de um desafio da Digital Innovation One (DIO) e simula operações bancárias reais, aplicando princípios sólidos de Programação Orientada a Objetos (POO) e tratamento rigoroso de regras de negócio.

---

## 📋 Sobre o Projeto

O **Sistema Bancário S** permite que usuários criem contas, façam login seguro utilizando senhas (com estrutura preparada para hash SHA-256) e gerenciem suas finanças através de contas corrente e poupança.

A aplicação foi projetada com foco na segurança das operações, garantindo que não ocorram saques sem saldo, transferências para contas inexistentes ou criação de contas com formatos inválidos.

---

## ✨ Funcionalidades

O sistema conta com um menu interativo completo. As principais funcionalidades incluem:

- **Gestão de Clientes:**
  - Cadastro de novos clientes com validação rigorosa de dados (Nome, formato da Conta e Senha numérica de 6 dígitos).
  - Sistema de Login de acesso simulando sessões ativas.
- **Operações Financeiras:**
  - **Depósitos:** Suporte para depositar tanto na Conta Corrente quanto na Conta Poupança.
  - **Saques:** Retiradas com validação de saldo (impede que o cliente fique com saldo negativo).
  - **Transferências:** Transferências entre diferentes tipos de contas (Corrente/Poupança) e entre clientes diferentes cadastrados no mesmo banco.
  - **Consulta de Saldo:** Extrato consolidado mostrando o montante de todas as contas vinculadas ao cliente.

---

## 🛠️ Arquitetura e Tecnologias Aplicadas

O projeto foi estruturado utilizando o padrão MVC (Model-View-Controller) simplificado para console, separando claramente as responsabilidades das classes.

- **Linguagem:** Java.
- **Programação Orientada a Objetos (POO):** Uso extensivo de Herança (`Account`), Polimorfismo e Abstração via Interfaces (`IAccount`, `IClient`).
- **Tratamento de Exceções Customizadas:** Criação de um pacote exclusivo (`com.system.exceptions`) para regras de negócio, como `WithoutFinancialResourcesException` (saldo insuficiente) e `CustomerAlreadyExistsException` (conta duplicada).
- **Estruturas de Dados Modernas:** Utilização de `Records` no Java (`KeyAccount`) para representar chaves de mapeamento imutáveis de forma limpa e eficiente.
- **Precisão Financeira:** Uso de `BigDecimal` com arredondamento (RoundingMode) para evitar problemas de ponto flutuante em transações financeiras.
- **Validações (Regex):** Classe utilitária `Validator` utilizando expressões regulares para garantir a integridade dos dados de entrada.

---

## 📁 Estrutura de Pacotes

A organização do código foi pensada para ser escalável:

- `com.system`: Contém a classe `Main` (ponto de entrada).
- `com.system.controller`: Responsável por gerenciar os fluxos de menu e interação com o usuário via `Scanner`.
- `com.system.model`: Entidades principais (`Bank`, `Client`, `CheckingAccount`, `SavingsAccount`) e interfaces.
- `com.system.enums`: Tipos enumerados (ex: Tipos de Conta).
- `com.system.exceptions`: Exceções personalizadas.
- `com.system.util`: Classes utilitárias estáticas (Formatação de Moeda, Validação, Criptografia).

---

## 🚀 Como Executar o Projeto

**Pré-requisitos:**

- Java Development Kit (JDK) versão 17 ou superior instalada em sua máquina.

**Passo a passo:**

1. Clone o repositório para sua máquina local:

   git clone https://github.com/SEU_USUARIO/dio-desafio-banco.git

2. Navegue até o diretório raiz do projeto.
3. Compile os arquivos Java ou abra a pasta diretamente na sua IDE favorita (IntelliJ IDEA, Eclipse, VS Code).
4. Execute a classe principal localizada em:
   `src/main/java/com/system/Main.java`
5. Interaja com o menu diretamente pelo terminal!

---

## 👨‍💻 Desenvolvido por

**Bruno** - Desenvolvedor Full Stack

---

# Representação UML

```mermaid
classDiagram
    direction TB

    class Main {
        +main(args: String[]) void
    }

    class ControllerSystemBank {
        -bank : Bank
        ~inputSystem : Scanner
        +actionSystem() void
        +actionSystemClient() void
        -actionDeposit() void
        -actionWithdraw() void
        -actionTransfer() void
        -actionViewAmount() void
    }

    class Bank {
        -clients : HashMap~KeyAccount, Client~
        -clientLogged : Client
        -loginSystem : LoginSystem
        -AGENCY_NUMBER_ACCOUNT : String
        +getClient(keyAccount: KeyAccount) Client
        +isHaveClientSystem(keyAccount: KeyAccount) boolean
        +logIn(numberAccount: String, password: String) boolean
        +registerClient(numberAccount: String, name: String, password: String) void
        +deposit(value: double, accountTypes: AccountTypes) void
        +withdraw(value: double, accountTypes: AccountTypes) void
        +transfer(numberClientReceiver: String, accountTypesReceiver: AccountTypes, accountTypesTransfer: AccountTypes, value: double) void
        +getViewAmount() String
        +exitClient() void
    }

    class LoginSystem {
        +isLogin(oldPassword: String, password: String) boolean
    }

    class KeyAccount {
        <<record>>
        -numberAgencyBank : String
        -numberAccount : String
        +equals(o: Object) boolean
        +hashCode() int
    }

    class IClient {
        <<interface>>
        +getSavingsAccount() IAccount
        +getCheckingAccount() IAccount
        +getAccountClient() String
        +getAmount() String
    }

    class Client {
        -numberAccount : String
        -name : String
        -numberBankBranch : String
        -checkingBankAccount : Account
        -savingsAccount : Account
        -password : String
        +getSavingsAccount() IAccount
        +getCheckingAccount() IAccount
        +getAccountClient() String
        +getAmount() String
        +getPassword() String
    }

    class IAccount {
        <<interface>>
        +deposit(value: double) void
        +withdraw(value: double) void
        +transfer(value: double, account: IAccount) void
        +getAmount() double
    }

    class Account {
        <<abstract>>
        -amount : double
        +deposit(value: double) void
        +withdraw(value: double) void
        +transfer(value: double, account: IAccount) void
        +getAmount() double
    }

    class CheckingAccount {
    }

    class SavingsAccount {
    }

    class AccountTypes {
        <<enumeration>>
        SAVINGSACCOUNT
        CHECKINGACCOUNT
    }

    class FormatNumber {
        +formatMoney(value: BigDecimal)$ double
    }

    class SimpleSha256 {
        +hash(password: String)$ String
        +verify(password: String, storedHash: String)$ boolean
    }

    class Validator {
        +validateName(name: String)$ boolean
        +validateAgencyNumber(agency: String)$ boolean
        +validateClientNumber(client: String)$ boolean
        +validatePassword(password: String)$ boolean
    }

    %% Relacionamentos
    Main --> ControllerSystemBank : instancia
    ControllerSystemBank *-- Bank : contem
    Bank *-- LoginSystem : composicao
    Bank o-- Client : gerencia (HashMap)
    Bank ..> KeyAccount : usa como chave
    Client ..|> IClient : implementa
    Client *-- Account : possui (checking & savings)
    Account ..|> IAccount : implementa
    CheckingAccount --|> Account : herda
    SavingsAccount --|> Account : herda
    Bank ..> AccountTypes : usa
    ControllerSystemBank ..> AccountTypes : usa
```
