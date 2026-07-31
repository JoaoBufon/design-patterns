# Chain of Responsibility

## Intenção

Passar uma solicitação por uma cadeia de tratadores até que um deles a processe,
evitando acoplar o remetente a um destinatário específico.

## Como funciona

Cada `Handler` implementa a mesma operação e mantém uma referência opcional para o
próximo tratador. Ao receber a solicitação, pode processá-la, interromper a cadeia
ou encaminhá-la. Filtros HTTP, validações e níveis de suporte são exemplos comuns.
A política precisa deixar claro se apenas um ou vários tratadores podem atuar.

## Participantes

- **Handler:** contrato e, frequentemente, lógica de encadeamento.
- **Concrete Handler:** decide se e como trata a solicitação.
- **Client:** monta a cadeia e envia a solicitação ao primeiro elemento.

## Quando usar

Use quando mais de um objeto puder tratar a requisição, quando a escolha deva
ocorrer em execução ou quando etapas independentes precisarem ser rearranjadas.

## Vantagens e limitações

Reduz o acoplamento e permite alterar a ordem e os elementos da cadeia. Uma
solicitação pode terminar sem tratamento, e cadeias extensas dificultam rastrear o
fluxo. Convém definir um comportamento final explícito e evitar ciclos.

## Implementação neste projeto

`SupportHandler` contém a referência para o próximo tratador e a lógica de
encaminhamento. Atendimento básico, suporte técnico e gerência tratam níveis
distintos. A tela envia toda solicitação ao primeiro elemento e mostra cada repasse
até o handler que consegue resolvê-la.

### Necessidade atendida

O emissor não deveria selecionar manualmente qual setor resolve cada nível de
problema. Essa decisão varia e pode receber novos níveis. A cadeia distribui a
responsabilidade: cada handler conhece apenas sua própria regra e o próximo elo.

### Diagrama de classes

```text
ChainOfResponsibilityExample --> SupportHandler
                                      | next o----> SupportHandler
                                      | handle(request)
                            +---------+---------+
                            |         |         |
                    BasicSupport  Technical  Management
                       Handler     Handler     Handler

SupportRequest --> RequestLevel
Fluxo: Basic -> Technical -> Management -> resultado
```

### Responsabilidade e utilidade das classes

- **`SupportRequest`:** solicitação imutável com nível e descrição; transporta os
  dados sem conhecer quem os tratará.
- **`SupportHandler`:** handler-base. Implementa a lógica comum de tratar, encaminhar
  ou finalizar, além de armazenar a referência `next`.
- **Handlers concretos:** implementam somente `canHandle()` e seu nome, isolando a
  regra de responsabilidade de cada setor.
- **`ChainOfResponsibilityExample`:** monta a ordem uma vez e sempre aciona o primeiro elo.

### Fluxo no exemplo interativo

- O usuário classifica e descreve uma solicitação.
- Cada handler verifica sua regra e, se necessário, chama o próximo.
- O processo continua sem devolver ao cliente a decisão sobre o destinatário.
- A saída registra os encaminhamentos até o handler que encerra o fluxo.

### O que observar na visualização

- Cinza identifica handlers ainda não visitados.
- Amarelo mostra um handler que recebeu a requisição, recusou-a e chamou `next`.
- Verde identifica o único handler que encerrou a cadeia.
- O trace abaixo dos cartões é o retorno real de `SupportHandler.handle()` e permite
  comparar o código com o caminho destacado.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/chainofresponsibility/implementation)
