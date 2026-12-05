# Arquitetura do sistema do restaurante

O laboratório possui duas versões independentes: uma SOAP e outra REST.
Cada versão tem seu próprio banco de dados.

As duas reutilizam o código das regras de negócio, mas não compartilham
os dados. Um pedido criado no SOAP não aparece automaticamente no REST.

```mermaid
flowchart LR
    subgraph SOAP["versão SOAP ― localhost:8080/restaurante"]
        A["Administração / Swing "] --> |SOAP/XML| S["Serviços SOAP / Tomcat 10.1 + Metro"]
        G["Garçom / Swing: registra pedidos"] --> |SOAP/XML| S

        WS["Celular: cardápio SOAP"] -->|HTTP/JSON público| B["BFF Servlet no Tomcat"]

        S --> US["Casos de uso / aplicação SOAP"]
        B --> US

        US --> DS["Domínio puro Java 18"]
        US --> PS["Porta Repositório / Sessão]

        JS["JDBC + Flyway da versão SOAP"] -. implementa .-> PS
        JS --> DSB[("MySQL: restaurante_soap")]
    end

    subgraph REST["Versão REST - localhost:8081"]
        T["Swagger UI / cliente HTTP: testes de pedidos"] -->|HTTP/JSON autenticado| R["Spring Boot REST"]

        WR["Celular: cardápio REST"] -->|HTTP/JSON público| R

        R --> UR["Casos de uso / aplicação REST"]

        UR --> DR["Dominio puro Java 18"]
        UR --> PR["Porta Repositorio / Sessao"]

        JR["JDBC + Flyway da versao REST"] -. implementa .-> PR
        JR --> DBR["MySQL: restaurante_rest"]
    end
```

##  Onde o Garçom faz o pedido?

Na versão SOAP, o garçom utiliza a janela swing `Tela Pedidos`:

1. Seleciona a mesa.
2. Clica em **Abrir Pedido**
3. Seleciona o produto e a quantidade.
4. Clica em **Adicionar**
5. O servidor SOAP verifica as regras e grava em `restaurante_soap`.
6. Ao finalizar o atendimento, clica em **fechar conta**.

## Como os pedidos são feitos na versão REST?

A API REST também oferece operações para abrir pedidos, adicionar items
e fechar contas.

No tutorial, essas operações são testadas pelo Swagger UI ou por um
cliente HTTP, com autenticação. Os dados ficam em `restaurante_rest`.

Ainda não existe uma tela de atendimentodo garçom ligada à API REST.

## Para que serve o cardápio no celular?

Serve para consultar categorias, produtos, descrições e preços.

O cardápio SOAP consulta os dadosda versão SOAP.
O cardápio REST consulta os dadosda versão REST.

Nenhum dos dois permite registrar pedidos na implementação atual.

## Por que os componentes aparecem duas vezes?

Cada aplicação executa suas próprias instancias dos casos de uso,
do dominio e da infraestrutura de preferencia.

Reutilizar o mesmo código Java não significa compartilhar o mesmo banco.

## O que representa a seta pontilhada?

A seta `implementa` indica que o repósitorio JDBC force a implementação
da interface `Repositório`, utilizada pelos casos de uso.

Ela representa uma relação entre os componentes do código.
Não representa sincronização entre os bancos.