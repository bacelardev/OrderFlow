git status# OrderFlow API

API REST desenvolvida em **Java + Spring Boot** para demonstrar, na prática, a aplicação de **Design Patterns** em um fluxo de processamento de pedidos.

O projeto foi criado como entrega de um desafio de padrões de projeto e procura mostrar não apenas a estrutura dos padrões, mas **onde eles resolvem problemas reais de organização, desacoplamento e extensibilidade**.

## Funcionalidades

- Criar pedidos com um ou mais itens;
- Calcular automaticamente o valor total;
- Validar o pedido por uma cadeia de regras;
- Processar pagamentos simulados via PIX, cartão de crédito ou boleto;
- Listar pedidos;
- Buscar pedido por ID;
- Cancelar pedidos;
- Tratamento global de erros e validação de entrada;
- Endpoint explicativo dos padrões utilizados;
- Banco H2 em memória para execução rápida.

## Design Patterns aplicados

### 1. Strategy

O padrão **Strategy** foi aplicado no processamento de pagamentos.

Cada forma de pagamento possui uma classe independente que implementa `PaymentStrategy`:

```text
PaymentStrategy
├── PixPaymentStrategy
├── CreditCardPaymentStrategy
└── BoletoPaymentStrategy
```

O `OrderService` não precisa conhecer `if/else` para cada meio de pagamento. O `PaymentStrategyResolver` seleciona a estratégia adequada em tempo de execução.

Isso facilita adicionar novas formas de pagamento sem alterar a regra principal do pedido.

### 2. Chain of Responsibility

O padrão **Chain of Responsibility** organiza as validações do pedido:

```text
CustomerValidationHandler
          ↓
ItemsValidationHandler
          ↓
StockValidationHandler
```

Cada handler possui apenas uma responsabilidade. Uma nova validação pode ser adicionada à cadeia sem concentrar todas as regras dentro do `OrderService`.

### 3. Singleton

Os principais componentes da aplicação são gerenciados pelo Spring Container. Por padrão, beans como `@Service`, `@Component`, `@RestController` e os beans registrados via `@Bean` possuem escopo **singleton** dentro do `ApplicationContext`.

Neste projeto isso se aplica, por exemplo, ao `OrderService`, ao `PaymentStrategyResolver` e às implementações de `PaymentStrategy`.

## Arquitetura

```text
HTTP Request
    │
    ▼
OrderController
    │
    ▼
OrderService
    │
    ├────► Chain of Responsibility
    │       ├─ Cliente
    │       ├─ Itens
    │       └─ Estoque
    │
    ├────► PaymentStrategyResolver
    │                │
    │                ▼
    │          PaymentStrategy
    │          ├─ PIX
    │          ├─ Cartão
    │          └─ Boleto
    │
    ▼
OrderRepository
    │
    ▼
H2 Database
```

## Tecnologias

- Java 21
- Spring Boot 4.1.0
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- Gradle
- JUnit 5
- Docker

## Estrutura principal

```text
src/main/java/com/bacelar/orderflow
├── config
├── controller
├── domain
├── dto
├── exception
├── mapper
├── payment
├── repository
├── service
└── validation
```

## Executando o projeto

### Pré-requisitos

- Java 21
- Gradle compatível com Spring Boot 4.1.0

Execute:

```bash
gradle bootRun
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

### Executando com Docker

```bash
docker build -t orderflow-api .
docker run --rm -p 8080:8080 orderflow-api
```

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/orders` | Cria e processa um pedido |
| `GET` | `/api/orders` | Lista os pedidos |
| `GET` | `/api/orders/{id}` | Busca um pedido |
| `PATCH` | `/api/orders/{id}/cancel` | Cancela um pedido |
| `GET` | `/api/patterns` | Mostra os padrões utilizados |

## Exemplo de criação de pedido

```json
{
  "customerName": "Guilherme Bacelar",
  "paymentMethod": "PIX",
  "items": [
    {
      "productName": "Teclado mecânico",
      "quantity": 1,
      "unitPrice": 249.90
    },
    {
      "productName": "Mouse",
      "quantity": 2,
      "unitPrice": 89.90
    }
  ]
}
```

Formas de pagamento aceitas:

```text
PIX
CREDIT_CARD
BOLETO
```

## Exemplo de resposta

```json
{
  "id": 1,
  "customerName": "Guilherme Bacelar",
  "paymentMethod": "PIX",
  "status": "APPROVED",
  "total": 429.70,
  "paymentMessage": "Pagamento PIX aprovado. QR Code simulado gerado para o pedido.",
  "createdAt": "2026-08-23T19:00:00",
  "items": [
    {
      "id": 1,
      "productName": "Teclado mecânico",
      "quantity": 1,
      "unitPrice": 249.90,
      "subtotal": 249.90
    }
  ]
}
```

## H2 Console

Com a aplicação em execução:

```text
http://localhost:8080/h2-console
```

Configuração:

```text
JDBC URL: jdbc:h2:mem:orderflow
User: sa
Password: (vazio)
```

## Testes

```bash
gradle test
```

Os testes cobrem a escolha das estratégias de pagamento e o comportamento da cadeia de validações.

## Como evoluir

Algumas extensões possíveis:

- trocar H2 por PostgreSQL ou MySQL;
- integrar um gateway de pagamento real;
- adicionar autenticação com Spring Security/JWT;
- implementar estoque persistido;
- documentar a API com OpenAPI/Swagger;
- adicionar novos padrões, como Factory Method, Observer ou Facade.

## Objetivo acadêmico

Este projeto demonstra como Design Patterns podem ser aplicados em uma API Spring de forma prática, mantendo responsabilidades separadas e permitindo evolução do código com menor acoplamento.
