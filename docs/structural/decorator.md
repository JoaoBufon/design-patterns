# Decorator

## Intenção

Adicionar responsabilidades a um objeto dinamicamente por composição, sem alterar
sua classe nem criar uma subclasse para cada combinação possível.

## Como funciona

O componente e os decorators implementam a mesma interface. Um decorator guarda
outro componente, delega a operação e acrescenta comportamento antes ou depois da
delegação. Decorators podem ser empilhados: um fluxo pode receber buffering,
compactação e criptografia em combinações diferentes.

## Participantes

- **Component:** contrato comum.
- **Concrete Component:** objeto base que executa o comportamento principal.
- **Base Decorator:** mantém e delega para outro componente.
- **Concrete Decorator:** adiciona uma responsabilidade específica.

## Quando usar

Use quando responsabilidades forem opcionais e combináveis, quando precisarem ser
adicionadas em execução ou quando herança produzir muitas subclasses para todas as
combinações.

## Vantagens e limitações

Favorece composição, mantém cada responsabilidade pequena e permite combinações
flexíveis. Em contrapartida, cria vários objetos pequenos, a ordem dos decorators
pode alterar o resultado e depurar uma cadeia longa exige atenção. Um Proxy possui
estrutura parecida, mas controla o acesso; um Decorator amplia o comportamento.

## Implementação neste projeto

`Beverage` é o componente comum e `SimpleCoffee` é o objeto base.
`BeverageDecorator` mantém outra bebida, enquanto `MilkDecorator` e
`ChocolateDecorator` acrescentam descrição e preço. As caixas de seleção da tela
montam a cadeia em execução e exibem cada camada aplicada ao café.

### Necessidade atendida

Leite e chocolate são responsabilidades opcionais e combináveis. Criar subclasses
para café com leite, com chocolate e com ambos causaria uma explosão de combinações.
Como decorators preservam o contrato da bebida, cada adicional pode envolver o
resultado anterior em qualquer ordem.

### Diagrama de classes

```text
                 Beverage <<Component>>
                 | getDescription()
                 | getCost()
                    ^          ^
                    |          |
            SimpleCoffee   BeverageDecorator
                           o-- Beverage decorada
                              ^            ^
                              |            |
                       MilkDecorator  ChocolateDecorator

DecoratorExample --> [ChocolateDecorator [MilkDecorator [SimpleCoffee]]]
```

### Responsabilidade e utilidade das classes

- **`Beverage`:** contrato idêntico para componente e decorators, possibilitando o
  empilhamento transparente.
- **`SimpleCoffee`:** componente concreto com comportamento e preço básicos.
- **`BeverageDecorator`:** decorator-base que guarda e protege a delegação para outra
  bebida, evitando repetição nas subclasses.
- **Decorators concretos:** delegam primeiro e acrescentam sua própria descrição e
  custo ao resultado recebido.
- **`DecoratorExample`:** constrói a cadeia a partir das opções, mas consome o objeto
  final apenas como `Beverage`.

### Fluxo no exemplo interativo

- A tela inicia sempre com `SimpleCoffee`.
- Cada adicional marcado envolve o objeto atual com um novo decorator.
- A chamada final atravessa toda a cadeia, acumulando descrição e preço.
- Desmarcar ou reordenar adicionais muda a composição sem criar novas subclasses.

### O que observar na visualização

- `SimpleCoffee` permanece como componente-base e ponto final da delegação.
- Cada adicional selecionado ocupa uma camada que envolve o objeto anterior.
- Alterar a ordem troca qual decorator é externo sem criar uma nova classe de bebida.
- O log acompanha a ida das chamadas para dentro e o acúmulo de custo na volta.

[Pacote da implementação](../../src/designpatterns/gof/structural/decorator/implementation)
