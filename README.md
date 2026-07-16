# Cadastro de Clientes com JSF, JPA e PostgreSQL

Aplicação web completa para cadastro e listagem de clientes, organizada em camadas.

## Tecnologias

- Java 17
- Maven
- Jakarta EE 10
- Jakarta Faces (JSF)
- CDI
- JPA
- PostgreSQL
- Payara Server
- Docker e Docker Compose
- JUnit 5 e Mockito

## Arquitetura

```text
Página JSF (index.xhtml)
        ↓
ClienteController
        ↓
ClienteService (validações e regras de negócio)
        ↓
ClienteRepository
        ↓
JPA / PostgreSQL
```

## Regras implementadas

- Nome obrigatório com pelo menos 3 caracteres.
- E-mail obrigatório e válido.
- E-mail não pode ser duplicado.
- Telefone obrigatório.
- O e-mail é salvo em letras minúsculas.

## Estrutura principal

```text
src/main/java/br/com/henrique/clientes
├── controller/ClienteController.java
├── entity/Cliente.java
├── repository/ClienteRepository.java
└── service
    ├── ClienteService.java
    └── RegraNegocioException.java
```

## Executar tudo com Docker

É necessário ter Docker e Docker Compose instalados.

```bash
docker compose up --build
```

Acesse:

```text
http://localhost:8080/cadastro-clientes/
```

Administração do Payara:

```text
http://localhost:4848
```

## Executar somente o PostgreSQL

```bash
docker compose up -d postgres
```

Configuração do banco:

```text
Host: localhost
Porta: 5432
Banco: clientes_db
Usuário: clientes_user
Senha: clientes_password
```

## Rodar os testes

```bash
mvn test
```

## Gerar o WAR

```bash
mvn clean package
```

Arquivo gerado:

```text
target/cadastro-clientes.war
```

## Parar os containers

```bash
docker compose down
```

Para apagar também os dados persistidos:

```bash
docker compose down -v
```

## Observação

O projeto usa criação automática da tabela para facilitar o estudo. Em aplicações de produção, prefira ferramentas de migração como Flyway ou Liquibase e não mantenha senhas diretamente no `docker-compose.yml`.

## Relacionamentos JPA adicionados

O projeto agora demonstra os principais relacionamentos usados em bancos relacionais:

- **Cliente ↔ Endereço — `@OneToOne`**: cada cliente possui um endereço exclusivo. A tabela `clientes` contém a chave estrangeira `endereco_id`.
- **Cliente → Pedidos — `@OneToMany` / `@ManyToOne`**: um cliente pode ter vários pedidos, e cada pedido pertence a um cliente. A tabela `pedidos` contém `cliente_id`.
- **Pedido ↔ Produto — `@ManyToMany`**: um pedido pode conter vários produtos e um produto pode aparecer em vários pedidos. O PostgreSQL cria a tabela associativa `pedido_produtos`.

Entidades: `Cliente`, `Endereco`, `Pedido` e `Produto`.

Também foram incluídos `ProdutoRepository`, `PedidoRepository`, `ProdutoService`, `PedidoService` e testes específicos dos relacionamentos e regras de negócio.

### Modelo simplificado

```text
Cliente 1 ───── 1 Endereco
Cliente 1 ───── N Pedido
Pedido  N ───── N Produto
              (pedido_produtos)
```

Ao cadastrar um cliente pela tela JSF, o endereço é persistido automaticamente por `cascade = CascadeType.ALL`.
