# Projeto E-commerce

Este projeto é um sistema e-commerce abrangente desenvolvido como parte do curso da Udemy [Spring Boot & Apache Kafka - Crie um projeto completo](https://www.udemy.com/course/spring-boot-kafka/).

## Visão Geral

Esta plataforma de e-commerce consiste em múltiplos microsserviços que trabalham juntos para lidar com diferentes aspectos de uma loja online. O sistema é construído usando Spring Boot e utiliza o Apache Kafka para comunicação assíncrona entre os serviços.

## Estrutura do Projeto

O projeto é organizado em vários microsserviços:

- **clientes**: Gerencia clientes e operações relacionadas a usuários
- **faturamento**: Gerencia processamento de faturas e pagamentos
- **logistica**: Lida com gerenciamento de estoque e operações logísticas
- **pedidos**: Gerencia o processamento de pedidos e ciclo de vida dos pedidos
- **produtos**: Lida com catálogo de produtos e estoque
- **servicos**: Serviços e utilitários comuns compartilhados entre o sistema

## Informações do Curso

Este projeto foi construído acompanhando o curso da Udemy "Spring Boot & Apache Kafka - Crie um projeto completo". O curso fornece experiência prática com:

- Construção de microsserviços com Spring Boot
- Implementação de arquitetura orientada a eventos
- Uso do Apache Kafka para comunicação entre serviços
- Desenvolvimento de uma solução completa de e-commerce

## Tecnologias Utilizadas

- Spring Boot
- Apache Kafka
- Arquitetura de Microsserviços
- Design Orientado a Eventos

## Começando

Para executar este projeto, você precisará iniciar todos os microsserviços individuais e garantir que seu cluster Kafka esteja em execução. Cada serviço pode ser encontrado em seu respectivo diretório.