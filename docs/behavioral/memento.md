# Memento

## Intenção

Capturar e armazenar o estado interno de um objeto para restaurá-lo posteriormente,
sem expor os detalhes que preservam seu encapsulamento.

## Como funciona

O `Originator` cria um `Memento` contendo uma fotografia de seu estado e também
sabe restaurá-la. O `Caretaker` guarda os mementos, mas não deve interpretar nem
alterar seu conteúdo. Um editor pode salvar estados em uma pilha para implementar
undo. Mementos devem ser instantâneos independentes ou claramente imutáveis.

## Participantes

- **Originator:** possui o estado, cria mementos e restaura estados.
- **Memento:** fotografia encapsulada do estado.
- **Caretaker:** organiza o histórico sem acessar o conteúdo interno.

## Quando usar

Use para undo, checkpoints ou recuperação quando expor os campos do objeto violaria
seu encapsulamento. É apropriado quando a restauração de uma fotografia completa é
mais simples do que inverter cada operação.

## Vantagens e limitações

Preserva o encapsulamento e separa o histórico do objeto de domínio. Fotografias
grandes podem consumir muita memória, e referências mutáveis exigem cópia profunda.
Também é necessário definir limites, expiração e descarte do histórico.

## Implementação neste projeto

`TextDocument` é o originator e produz `TextDocument.Memento`, cujo estado privado
só ele consegue interpretar. `DocumentHistory` guarda uma pilha dessas fotografias
como caretaker. A tela permite salvar versões, editar livremente e restaurar o
último checkpoint sem expor o conteúdo interno do memento.

### Necessidade atendida

O editor precisa recuperar versões anteriores, mas entregar seus campos ao histórico
quebraria encapsulamento. O originator produz uma fotografia opaca e continua sendo
o único objeto capaz de interpretar sua estrutura interna.

### Diagrama de classes

```text
MementoExample --> TextDocument <<Originator>>
                         | createMemento()
                         | restore(Memento)
                         v
                  TextDocument.Memento
                  - content (privado)
                         ^
                         | guarda sem ler
                  DocumentHistory <<Caretaker>>
                  o-- Deque<Memento>
```

### Responsabilidade e utilidade das classes

- **`TextDocument`:** originator e dono do conteúdo; decide o que salvar e restaurar.
- **`TextDocument.Memento`:** fotografia imutável cujo campo privado preserva encapsulamento.
- **`DocumentHistory`:** caretaker que organiza a pilha sem inspecionar o estado.
- **`MementoExample`:** solicita checkpoints e apresenta a versão restaurada.

### Fluxo no exemplo interativo

- Salvar cria um memento com o conteúdo atual e o empilha.
- Edições posteriores não modificam fotografias anteriores.
- Restaurar entrega o último objeto opaco a `TextDocument`.
- O originator lê seu estado privado e a tela apresenta a versão recuperada.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/memento/implementation)
