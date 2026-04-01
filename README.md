# Sistema de Gerenciamento de Pedidos com Microsserviços, MongoDB e Kafka

Projeto pronto para o desafio final do curso, seguindo a arquitetura pedida:

- **order-service**: recebe pedidos via API REST e publica no Kafka.
- **processing-service**: consome o tópico `pedidos` e salva no MongoDB.
- **print-service**: consome o tópico `pedidos` e imprime o processamento no console.
- **Spring Boot Actuator** habilitado nos 3 serviços.
- **Docker Compose** incluído como extra para subir Kafka, MongoDB e os microsserviços.

## Arquitetura

```text
Usuário -> order-service (POST /orders)
             |
             v
        Kafka topic: pedidos
          |                       |                        v               v
processing-service     print-service
salva no MongoDB       imprime no console
```

## Tecnologias usadas

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Kafka
- Spring Data MongoDB
- Spring Boot Actuator
- Docker / Docker Compose

## Estrutura do projeto

```text
microservices-pedidos-kafka-mongodb
├── order-service
├── processing-service
├── print-service
├── docker-compose.yml
├── pom.xml
└── README.md
```

## Portas padrão

- **order-service**: `8081`
- **processing-service**: `8082`
- **print-service**: `8083`
- **Kafka externo (host)**: `9094`
- **MongoDB**: `27017`

## 1) Como rodar manualmente

### Subir Kafka e MongoDB

Na raiz do projeto:

```bash
docker compose up -d kafka mongo
```

### Rodar o order-service

```bash
cd order-service
mvn spring-boot:run
```

### Rodar o processing-service

```bash
cd processing-service
mvn spring-boot:run
```

### Rodar o print-service

```bash
cd print-service
mvn spring-boot:run
```

## 2) Como rodar tudo com Docker Compose

Na raiz do projeto:

```bash
docker compose up --build
```

## 3) Como testar no Postman ou Insomnia

### Criar pedido

**POST** `http://localhost:8081/orders`

Body JSON:

```json
{
  "cliente": "Anderson",
  "produto": "Notebook",
  "valor": 4500.90,
  "itens": [
    {"nome": "Notebook", "quantidade": 1},
    {"nome": "Mouse", "quantidade": 1}
  ],
  "enderecoEntrega": {
    "cidade": "Diadema",
    "estado": "SP"
  }
}
```

Você deve receber uma resposta parecida com:

```json
{
  "id": "uuid-gerado",
  "createdAt": "2026-04-01T...",
  "sourceService": "order-service",
  "status": "CREATED",
  "data": {
    "cliente": "Anderson",
    "produto": "Notebook",
    "valor": 4500.9,
    "itens": [...],
    "enderecoEntrega": {...}
  }
}
```

### Ver pedidos gerados no order-service

**GET** `http://localhost:8081/orders`

### Ver quantidade de pedidos gerados

**GET** `http://localhost:8081/orders/count`

### Ver pedidos persistidos no Mongo pelo processing-service

**GET** `http://localhost:8082/orders/persisted`

### Ver o histórico em memória do print-service

**GET** `http://localhost:8083/prints`

### Ver contador do print-service

**GET** `http://localhost:8083/prints/count`

## 4) Testes esperados

Depois do `POST /orders`, confirme:

1. O **order-service** respondeu com o pedido criado.
2. O **print-service** exibiu o pedido no console.
3. O **processing-service** salvou o pedido no MongoDB.
4. O endpoint `GET http://localhost:8082/orders/persisted` retornou o pedido salvo.
5. Os endpoints do Actuator responderam com status saudável.

## 5) Endpoints Actuator

- `http://localhost:8081/actuator/health`
- `http://localhost:8081/actuator/metrics`
- `http://localhost:8082/actuator/health`
- `http://localhost:8082/actuator/metrics`
- `http://localhost:8083/actuator/health`
- `http://localhost:8083/actuator/metrics`

## 6) Validando no MongoDB

Se quiser conferir direto no banco:

```bash
docker exec -it mongo mongosh
```

Depois:

```javascript
use ordersdb
db.orders.find().pretty()
```

## 7) Observações importantes

- O tópico Kafka usado no projeto é **`pedidos`**.
- O `processing-service` e o `print-service` usam **grupos de consumo diferentes**, então os dois recebem a mesma mensagem.
- O modelo do pedido é **dinâmico**, pois o conteúdo principal fica em `data`.
- O `GET /orders` no `order-service` é um extra opcional pedido no enunciado.

## 8) Como subir no GitHub

Depois de testar tudo:

```bash
git init
git add .
git commit -m "feat: projeto final com microsservicos, kafka e mongodb"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git
git push -u origin main
```

## 9) Sugestão de nome para o repositório

```text
microservices-pedidos-kafka-mongodb
```

## 10) Extras já incluídos

- `GET /orders` no `order-service`
- contador de pedidos no `order-service`
- contador e histórico no `print-service`
- Dockerfiles para os 3 serviços
- `docker-compose.yml` para subir a arquitetura
- coleção Postman na pasta `postman`
