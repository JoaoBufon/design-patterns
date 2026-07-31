# State

## Intenção

Permitir que um objeto altere seu comportamento quando seu estado interno muda,
como se ele trocasse de classe em tempo de execução.

## Como funciona

O `Context` delega operações para um objeto `State` atual. Cada estado concreto
implementa o comportamento válido naquele momento e pode provocar uma transição
para outro estado. Isso substitui grandes blocos de `if` ou `switch` condicionados
ao estado por classes coesas. As transições podem ficar nos estados ou ser
centralizadas no contexto, conforme a regra do domínio.

## Participantes

- **Context:** mantém o estado atual e expõe a API ao cliente.
- **State:** contrato dos comportamentos dependentes de estado.
- **Concrete State:** executa uma fase específica e participa das transições.

## Quando usar

Use quando o comportamento variar bastante conforme um estado finito, quando houver
muitas condições repetidas ou quando transições e operações válidas precisarem
ficar explícitas.

## Vantagens e limitações

Isola comportamentos, elimina condicionais extensas e facilita adicionar estados.
Cria mais classes e pode ser desnecessário para poucas condições estáveis. State e
Strategy têm estrutura semelhante, mas State modela fases e transições internas;
Strategy representa algoritmos escolhidos pelo cliente ou configuração.

## Implementação neste projeto

`TrafficLight` é o contexto e começa em `RedState`. Os estados vermelho, verde e
amarelo fornecem instruções e controlam a próxima transição. A tela sempre chama
`change()` no contexto; o comportamento varia pela substituição do objeto State,
sem uma cadeia de condicionais.

### Necessidade atendida

O semáforo responde à mesma operação de maneira diferente em cada fase e possui
transições bem definidas. Um `switch` central cresceria com estados e repetiria
condições. Objetos State agrupam comportamento e transição da respectiva fase.

### Diagrama de classes

```text
StateExample --> TrafficLight <<Context>>
                       o-- TrafficLightState atual
                                   ^
                    +--------------+--------------+
                    |              |              |
                RedState       GreenState     YellowState
                    |              |              |
                    +--> Green ----+--> Yellow ---+--> Red

TrafficLight.change() --> state.change(context)
```

### Responsabilidade e utilidade das classes

- **`TrafficLightState`:** contrato de comportamento, instrução e transição.
- **`RedState`, `GreenState` e `YellowState`:** encapsulam o que significa estar em
  cada fase e qual estado deve assumir em seguida.
- **`TrafficLight`:** context que guarda o estado atual e delega `change()` sem testar tipos.
- **`StateExample`:** cliente que repete a mesma chamada e registra resultados diferentes.

### Fluxo no exemplo interativo

- O contexto começa com um objeto `RedState`.
- O botão chama `TrafficLight.change()`, que delega ao estado atual.
- Esse estado instala o sucessor no contexto.
- A próxima chamada é automaticamente atendida pelo novo objeto, fechando o ciclo.

### O que observar na visualização

- O semáforo materializa o comportamento atual, enquanto o cartão da direita revela
  qual classe concreta (`RedState`, `GreenState` ou `YellowState`) está ativa.
- O cliente chama sempre `TrafficLight.change()`; a seta explicita a delegação.
- O cartão do Context informa quando a referência State foi substituída.
- O log mostra que cada transição foi decidida pelo objeto ativo antes dela.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/state/implementation)
