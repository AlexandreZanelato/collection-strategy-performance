# Blacklist Customer Service


Este projeto demonstra a aplicação de **padrões de projeto** e **boas práticas** em um cenário simples de validação de CPF em uma blacklist.  
Também inclui **testes de performance com JMeter**, para comparar o impacto do uso de diferentes coleções (`HashSet`, `TreeSet`, `ArrayList`) aplicando o **Strategy Pattern aliado a um Factory**.

---

## Tecnologias utilizadas
- **Java 21**
- **Spring Boot**
- **Spring Data JPA**
- **H2 Database**
- **Gradle**
- **Docker / Docker Compose**
- **Apache JMeter**

---

## Padrões aplicados
- **Strategy Pattern** → As classes HashSetBlacklist, ArrayListBlacklist e TreeSetBlacklist implementam a interface BlacklistChecker.
- **Factory Method / Simple Factory** → A classe BlacklistFactory decide qual implementação de BlacklistChecker instanciar, baseado em uma String (HashSet, TreeSet, ArrayList).
- **Controller-Service-Repository (C-S-R)** → separação de responsabilidades.
- **Clean Code** → nomes claros, injeção de dependência, baixo acoplamento.

---

## Como rodar a aplicação

### 1. Via Gradle
./gradlew bootRun

### 2. Via Docker Compose
docker-compose up --build

### 3. Via Script sh
./run-jmeter.sh

O script abre automaticamente o relatório no navegador (quando executado no WSL/Windows).

## Estrutura de diretórios do JMeter
- **jmeter/test-plan.jmx** → plano de teste principal.
- **jmeter/resultados.jtl** → resultados brutos da execução.
- **jmeter/report** → pasta com arquivos para o relatório.

## Endpoints

- **src/main/resources/postman** → collection para testes.

### POST Customer
POST /customers/hashset

{
"cpf": "12345678902",
"name": "Pedro da Silva"
}

### GET Customer
GET /customers/12345678901

## Observações
O banco de dados H2 é configurado em memória, facilitando testes sem necessidade de dependência externa. Vem populado com 5 customers.

A seleção da estratégia de blacklist pode ser definida via endpoint no controller, permitindo validação nos testes sem alterar configuração em application.yml.

O padrão utilizado é Strategy, com auxílio de um Factory para facilitar a escolha da implementação.


Caso queira rodar os testes, precisa alterar, no plano de teste, **test-plan.jmx**, o endpoint do post conforme a collection escolhida.
```
<stringProp name="HTTPSampler.path">/customers/hashset</stringProp>
<stringProp name="HTTPSampler.path">/customers/treeset</stringProp>
<stringProp name="HTTPSampler.path">/customers/arraylist</stringProp>
```

É um projeto de estudo/demonstração.

Pode ser usado como base para aprendizado.

Não é uma aplicação pronta para produção.
