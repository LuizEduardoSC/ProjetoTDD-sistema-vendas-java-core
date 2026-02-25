# Sistema de Gerenciamento de Vendas - Java Core

Este projeto é um sistema de backend robusto para gerenciamento de vendas, desenvolvido em Java. Ele foi projetado para demonstrar padrões de design avançados, separação de responsabilidades em camadas e técnicas de persistência genérica.

## 🚀 Principais Tecnologias e Padrões

- **Java SE**: Linguagem base do projeto.
- **Padrão Generic DAO**: Implementação de uma camada de persistência genérica que reduz drasticamente a duplicação de código CRUD.
- **Java Reflection & Annotations**: Uso de anotações customizadas (`@TipoChave`) e reflexão para mapeamento dinâmico de chaves primárias.
- **Camadas de Arquitetura**: 
    - **Domain**: Entidades de negócio de alta fidelidade.
    - **Service**: Regras de negócio e lógica de orquestração.
    - **DAO (Data Access Object)**: Abstração da camada de persistência.
- **Singleton Pattern**: Garantia de uma única instância para o mapa de persistência em memória.
- **JUnit & Mocking**: Suite de testes automatizados cobrindo as camadas de serviço e DAO.

## 🛠️ Arquitetura do Projeto

O projeto está estruturado da seguinte forma:

```text
src/
├── main/java/br/com/eduardo/
│   ├── anotacao/      # Anotações customizadas (ex: @TipoChave)
│   ├── dao/           # Implementações de DAO e lógica genérica
│   ├── domain/        # Entidades do sistema (Cliente, etc)
│   ├── exceptions/    # Exceções personalizadas de negócio
│   └── services/      # Camada de serviços (Lógica de Negócio)
└── test/java/br/com/eduardo/
    └── ...            # Testes unitários e Mocks
```

## 💡 Destaques Técnicos

### DAO Genérico
A classe `GenericDAO<T>` permite gerenciar qualquer entidade que implemente a interface `Persistente`, centralizando operações de `cadastrar`, `excluir`, `alterar` e `consultar`.

### Persistência Dinâmica
Através da anotação `@TipoChave`, o sistema identifica em tempo de execução qual método da classe de domínio fornece a chave única do objeto, permitindo que a persistência funcione de forma transparente para novas entidades.

## 🧪 Como Executar os Testes

O projeto utiliza o JUnit para validar as funcionalidades. Para rodar os testes:
1. Certifique-se de ter o JDK 17 ou superior instalado.
2. Utilize sua IDE de preferência (IntelliJ, Eclipse, VS Code).
3. Navegue até a pasta `src/test/java` e execute as classes `ClienteServiceTest` e `ClienteDAOTest`.

---
Desenvolvido como projeto prático para estudos avançados em Java e Arquitetura de Software.
