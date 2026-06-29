# Minipix - API de Contas Bancárias
    Regras de negócio
- Todas as contas possuem saldo e limite diário.
- Nome do Titular e CPF são obrigatórios.
- Somente usuários autenticados podem acessar a API.
- Saldo e limite diário devem ser valores positivos.

# Fluxo de Aplicação
1. Usuário faz login com OAuth.
2. OAuth retorna um JWT.
3. Cliente envia requisições com  token no header.
4. API valida token.
5. Controller processa e chama o service.
6. Service aplica as regras e chama o Repository.

# Modelo de Entidade Relacionamento
- Contas.
- Chaves pix.
- Favorecidos.
- Transferências pix.
- Comprovantes.

# minipix
Projeto Spring Boot criado para estudos de pos-graduacao.

## Requisitos
- Java 21
- Maven Wrapper incluido no projeto

## Como executar

```bash
./mvnw spring-boot:run
```

No Windows:

```cmd
mvnw.cmd spring-boot:run
```

## Testes

```bash
./mvnw test
```
