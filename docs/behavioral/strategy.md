# Strategy

## Intenção

Definir uma família de algoritmos, encapsular cada um e torná-los intercambiáveis
sem modificar o objeto que os utiliza.

## Como funciona

O `Context` recebe uma implementação da interface `Strategy` e delega a ela uma
parte variável do trabalho. A estratégia pode ser escolhida por configuração,
entrada ou regra de negócio. Por exemplo, um cálculo de frete pode usar estratégias
para entrega comum, expressa ou retirada, mantendo o fechamento do pedido estável.

## Participantes

- **Strategy:** contrato comum dos algoritmos.
- **Concrete Strategy:** variação específica do algoritmo.
- **Context:** possui os dados do fluxo e delega a etapa variável.
- **Client:** escolhe ou fornece a estratégia adequada.

## Quando usar

Use quando houver algoritmos alternativos, quando condicionais selecionarem
comportamentos ou quando uma regra precisar ser testada e evoluída isoladamente.
Em Java, estratégias pequenas podem ser funções ou lambdas.

## Vantagens e limitações

Favorece composição, elimina condicionais e permite testes independentes. O cliente
ou uma fábrica ainda precisa escolher a estratégia, e muitas variações triviais
podem fragmentar o código. O contrato deve fornecer dados suficientes sem expor
detalhes desnecessários do contexto.

## Implementação neste projeto

`ShippingStrategy` define o cálculo de frete. Entrega padrão, entrega expressa e
retirada na loja fornecem algoritmos diferentes. `Order` é o contexto e delega o
cálculo à estratégia atual. Na tela, peso e estratégia podem variar sem alterar a
classe do pedido.

### Necessidade atendida

O cálculo de frete varia por modalidade e novas políticas podem aparecer. Colocar
todas em condicionais dentro de `Order` misturaria regras e dificultaria testes. A
estratégia transforma cada algoritmo em uma dependência substituível do contexto.

### Diagrama de classes

```text
StrategyExample --> Order <<Context>>
                         o-- ShippingStrategy
                                  ^
                    +-------------+-------------+
                    |             |             |
          StandardShipping ExpressShipping StorePickup

Order.calculateShipping() --> strategy.calculate(weightKg)
```

### Responsabilidade e utilidade das classes

- **`ShippingStrategy`:** contrato da família de algoritmos e nome de apresentação.
- **`StandardShipping`:** combina taxa básica pequena e custo moderado por peso.
- **`ExpressShipping`:** aplica prioridade por meio de taxas mais altas.
- **`StorePickup`:** algoritmo válido que retorna custo zero sem caso especial no contexto.
- **`Order`:** context que valida o peso e delega o cálculo à estratégia atual.
- **`StrategyExample`:** seleciona e injeta o algoritmo apropriado em execução.

### Fluxo no exemplo interativo

- O usuário fornece o peso e escolhe uma política.
- A tela instancia uma implementação de `ShippingStrategy`.
- `Order` recebe a estratégia e chama o mesmo método para todas as modalidades.
- Trocar a seleção altera o cálculo sem modificar nem subclassificar o contexto.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/strategy/implementation)
