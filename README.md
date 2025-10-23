# 🧾 Sistema de Gerenciamento de Atendimento ao Cliente

## 🎯 Objetivo
O projeto tem como objetivo desenvolver um **sistema de gerenciamento de atendimento ao cliente** em **Java**, utilizando **listas encadeadas** para implementar **duas estruturas de dados fundamentais**:

- **Pilha:** utilizada para armazenar o **histórico de solicitações de serviço**.  
- **Fila:** utilizada para gerenciar a **ordem de atendimento dos clientes**.

A implementação segue rigorosamente as restrições definidas pelo enunciado, **sem o uso de funções prontas**, estruturas de dados abstratas ou coleções do Java.  

---

## ⚙️ Restrições da Implementação
- É **expressamente proibido** o uso de listas (`List`, `ArrayList`, `LinkedList`), arrays, `Stack`, `Queue`, `StringBuilder`, ou qualquer tipo abstrato de dados.
- Somente são permitidos:  
  **`String`**, **`int`**, **`float`**, **`try-catch`**, **`throws`** e **funções de entrada (`Scanner`, `System.in`, etc.)**.
- O método `length` pode ser utilizado **apenas para manipulação de Strings**.
- Todo o gerenciamento das estruturas é feito **manualmente**, através de **nós encadeados**.

---

## 🧩 Estrutura do Código

O sistema é composto pelas seguintes classes:

| Classe | Descrição |
|--------|------------|
| **`Solicitacao`** | Representa uma solicitação de serviço, contendo `id`, `descrição` e `data/hora`. |
| **`Cliente`** | Representa um cliente em atendimento, com `nome`, `identificação` e `motivo`. |
| **`NodeSolicitacao`** | Nó da lista encadeada utilizada na estrutura da **pilha**. |
| **`NodeCliente`** | Nó da lista encadeada utilizada na estrutura da **fila**. |
| **`Pilha`** | Implementa as operações da pilha (`push`, `pop`, `estaVazia`, `exibir`). |
| **`Fila`** | Implementa as operações da fila (`enfileirar`, `desenfileirar`, `estaVazia`, `exibir`). |
| **`SistemaAtendimento`** | Classe principal que contém o **menu interativo** para operação do sistema. |

---

## 🧠 Funcionamento Geral

### 🔸 Pilha (Histórico de Solicitações)
A **pilha** segue a lógica **LIFO** (*Last In, First Out* — último a entrar, primeiro a sair).  
Cada solicitação contém:
- ID da solicitação  
- Descrição do serviço  
- Data e hora  

**Operações disponíveis:**
- `push()` → adiciona uma nova solicitação ao topo da pilha.  
- `pop()` → remove a solicitação mais recente.  
- `estaVazia()` → verifica se o histórico está vazio.  
- `exibir()` → mostra todas as solicitações armazenadas.

---

### 🔸 Fila (Ordem de Atendimento)
A **fila** segue a lógica **FIFO** (*First In, First Out* — primeiro a entrar, primeiro a sair).  
Cada cliente contém:
- Nome  
- Identificação  
- Motivo do atendimento  

**Operações disponíveis:**
- `enfileirar()` → adiciona um cliente ao final da fila.  
- `desenfileirar()` → remove o primeiro cliente da fila.  
- `estaVazia()` → verifica se há clientes na fila.  
- `exibir()` → exibe a ordem atual de atendimento.

---

## 🖥️ Menu Principal

Durante a execução, o sistema apresenta o seguinte menu:

```
=== MENU PRINCIPAL ===
1 - Adicionar Solicitação ao Histórico (Pilha)
2 - Remover Solicitação do Histórico
3 - Exibir Histórico de Solicitações
4 - Adicionar Cliente à Fila
5 - Atender Próximo Cliente
6 - Exibir Fila de Atendimento
0 - Sair
```

O usuário pode inserir informações de solicitações e clientes, além de acompanhar o histórico e a fila em tempo real.

---

## 🧮 Estrutura Encadeada (Sem Arrays)
As classes `Pilha` e `Fila` utilizam **ponteiros de nós** para encadear os elementos manualmente.  
Essa abordagem garante que nenhuma estrutura automatizada de lista seja usada, cumprindo o requisito de implementação “do zero”.

**Exemplo de encadeamento:**
```
[Topo da Pilha] → [Nó 1] → [Nó 2] → [Nó 3] → null
```

```
[Frente da Fila] → [Nó 1] → [Nó 2] → [Nó 3] → [Fim da Fila]
```

---

## 🧾 Conclusão
O sistema cumpre todos os requisitos do exercício, permitindo:

- Controle do **histórico de solicitações (Pilha)**.  
- Gerenciamento da **ordem de atendimento (Fila)**.  
- Implementação manual das estruturas de dados.  
- Operações básicas de inserção, remoção e visualização.  

A solução é **simples, eficiente e didática**, demonstrando domínio dos conceitos de **estruturas de dados dinâmicas** em Java.

---

## 👥 Autores do Projeto
> Trabalho desenvolvido em grupo (até 4 acadêmicos).  
> Cada integrante deverá comprovar autoria conforme orientações do professor.
"# Sistema-Atendimento" 
