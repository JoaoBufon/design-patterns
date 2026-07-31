# Visitor

## Intenção

Adicionar novas operações a uma estrutura de objetos estável sem modificar as
classes dos elementos a cada nova operação.

## Como funciona

Cada `Element` implementa `accept(visitor)` e chama no visitor o método correspondente
ao seu tipo concreto. Essa **dupla seleção** escolhe a operação com base tanto no
visitor quanto no elemento. Uma árvore de documentos pode receber visitors para
exportação, validação e estatísticas sem colocar todas essas responsabilidades nos
nós.

## Participantes

- **Visitor:** declara uma operação para cada tipo concreto de elemento.
- **Concrete Visitor:** implementa uma operação sobre toda a estrutura.
- **Element:** declara a aceitação de visitors.
- **Concrete Element:** direciona o visitor ao método de seu tipo.
- **Object Structure:** armazena e percorre os elementos visitáveis.

## Quando usar

Use quando os tipos de elementos mudarem pouco, novas operações forem frequentes e
essas operações precisarem atravessar uma estrutura heterogênea.

## Vantagens e limitações

Agrupa cada operação, facilita adicionar novos visitors e pode acumular estado
durante a travessia. Em contrapartida, adicionar um novo tipo de elemento exige
alterar todos os visitors. O visitor também pode precisar de acesso que enfraquece
o encapsulamento dos elementos. Por isso, é inadequado quando a hierarquia de
elementos muda frequentemente.

## Implementação neste projeto

`Circle` e `Rectangle` são elementos com dupla seleção em `accept()`. `AreaVisitor`
calcula áreas e `ExportVisitor` gera texto, enquanto `Drawing` mantém a estrutura de
objetos. A tela adiciona formas heterogêneas e aplica ambas as operações sem colocar
essas responsabilidades nas classes das formas.

### Necessidade atendida

As formas são estáveis, mas novas operações — área, exportação e outras — podem ser
adicionadas frequentemente. Colocá-las em cada forma mistura responsabilidades. Um
visitor agrupa uma operação e usa dupla seleção para executar a versão correta para
o tipo concreto do elemento.

### Diagrama de classes

```text
VisitorExample --> Drawing o-- List<Shape>
                                   |
                         accept(ShapeVisitor)
                           +-------+-------+
                           v               v
                        Circle         Rectangle
                           \               /
                            +-------------+
                                   |
                     +-------------+-------------+
                     v                           v
                AreaVisitor                ExportVisitor
                     ..|> ShapeVisitor<T> <|..

Circle.accept(v) --> v.visit(Circle)  (dupla seleção)
```

### Responsabilidade e utilidade das classes

- **`Shape`:** element que aceita qualquer `ShapeVisitor<T>`.
- **`Circle` e `Rectangle`:** concrete elements; direcionam o visitor ao overload do
  próprio tipo e expõem apenas os dados necessários.
- **`ShapeVisitor<T>`:** declara uma operação por tipo concreto e define o tipo do resultado.
- **`AreaVisitor`:** reúne fórmulas geométricas em uma operação coesa.
- **`ExportVisitor`:** reúne regras de serialização sem alterar as formas.
- **`Drawing`:** object structure que armazena elementos heterogêneos e aplica um visitor a todos.
- **`VisitorExample`:** adiciona formas e executa dois visitors sobre a mesma estrutura.

### Fluxo no exemplo interativo

- O usuário cria um `Circle` ou `Rectangle` e o adiciona ao `Drawing`.
- `acceptAll()` envia o visitor para cada elemento pelo contrato `Shape`.
- `accept()` chama o overload correspondente ao tipo concreto, completando a dupla seleção.
- O mesmo conjunto produz uma exportação e uma área total sem ganhar novos métodos.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/visitor/implementation)
