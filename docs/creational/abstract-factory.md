# Abstract Factory

## Intenção

Fornecer uma interface para criar **famílias de objetos relacionados** sem expor
suas classes concretas. O cliente escolhe uma fábrica e recebe produtos que foram
projetados para funcionar juntos.

## Como funciona

Uma `AbstractFactory` declara um método de criação para cada tipo de produto. Cada
fábrica concreta produz uma variante completa da família. Por exemplo, uma
`UserInterfaceFactory` pode criar `Button` e `Checkbox`; as fábricas `WindowsFactory`
e `LinuxFactory` retornam componentes adequados a cada sistema. O cliente conhece
somente as interfaces da fábrica e dos produtos.

## Participantes

- **Abstract Factory:** contrato com as operações de criação.
- **Concrete Factory:** cria uma família específica de produtos.
- **Abstract Product:** contrato de um tipo de produto.
- **Concrete Product:** variante concreta pertencente a uma família.
- **Client:** usa apenas as abstrações da fábrica e dos produtos.

## Quando usar

Use quando o sistema precisar trabalhar com uma dentre várias famílias de objetos,
quando os produtos de uma família precisarem ser compatíveis ou quando a criação
deve ficar isolada do restante da aplicação.

## Vantagens e limitações

Garante a compatibilidade entre produtos, centraliza a criação e facilita trocar
uma família completa. Em contrapartida, adicionar um novo **tipo** de produto exige
alterar a interface da fábrica e todas as fábricas concretas.

## Implementação neste projeto

O exemplo representa uma loja de móveis. `FurnitureFactory` cria os produtos
abstratos `Chair` e `Table`. `ModernFurnitureFactory` produz somente móveis modernos,
enquanto `VictorianFurnitureFactory` produz somente móveis vitorianos. Na interface
Swing, o usuário escolhe uma família e o cliente recebe cadeira e mesa compatíveis
sem conhecer suas classes concretas.

### Necessidade atendida

A loja precisa trocar todo o estilo do mobiliário sem espalhar verificações de
“moderno ou vitoriano” pelo cliente. Além de esconder a construção, a fábrica deve
impedir a combinação acidental de produtos pertencentes a famílias diferentes.

### Diagrama de classes

```text
AbstractFactoryExample --> FurnitureFactory
                              | createChair()
                              | createTable()
                 +------------+------------+
                 |                         |
ModernFurnitureFactory        VictorianFurnitureFactory
         | cria                         | cria
   +-----+-----+                   +-----+-----+
   v           v                   v           v
ModernChair  ModernTable      VictorianChair VictorianTable
   ..|> Chair   ..|> Table       ..|> Chair    ..|> Table

..|> implementa       --> usa       "cria" produz o objeto
```

### Responsabilidade e utilidade das classes

- **`FurnitureFactory`:** contrato central do padrão. Obriga toda família a fornecer
  uma cadeira e uma mesa, mantendo o cliente independente das classes concretas.
- **`ModernFurnitureFactory`:** concentra a seleção dos produtos modernos. É o único
  ponto que conhece `ModernChair` e `ModernTable` como uma família.
- **`VictorianFurnitureFactory`:** realiza o mesmo papel para a família vitoriana.
- **`Chair` e `Table`:** produtos abstratos usados pelo cliente. Permitem executar as
  operações sem descobrir qual estilo concreto foi escolhido.
- **Produtos concretos:** guardam aparência e comportamento específicos da família.
- **`AbstractFactoryExample`:** cliente Swing. Seleciona uma fábrica uma única vez e
  trabalha somente com `FurnitureFactory`, `Chair` e `Table` depois disso.

### Fluxo no exemplo interativo

- O usuário seleciona a família e informa um objeto para colocar sobre a mesa.
- A tela escolhe uma fábrica concreta e solicita os dois produtos pelo contrato.
- A fábrica devolve objetos compatíveis; nenhuma classe de produto é instanciada
  diretamente pelo painel.
- Ao trocar a família, todo o conjunto muda sem alteração no restante do fluxo.

### O que observar na visualização

- O primeiro cartão revela qual fábrica concreta foi escolhida pelo cliente.
- Os cartões `Chair` e `Table` mostram simultaneamente o contrato abstrato e a classe concreta.
- Ambos ficam verdes porque foram produzidos pela mesma fábrica e pertencem à mesma família.
- O log evidencia que o painel não executa `new` nos produtos concretos.

[Pacote da implementação](../../src/designpatterns/gof/creational/abstractfactory/implementation)
