# Flyweight

## Intenção

Economizar memória compartilhando o estado imutável comum entre um grande número
de objetos semelhantes.

## Como funciona

O estado **intrínseco**, igual e reutilizável, fica no flyweight. O estado
**extrínseco**, que varia por ocorrência, permanece com o cliente e é passado às
operações. Uma `FlyweightFactory` mantém um cache e devolve a mesma instância para
uma chave já conhecida. Em um editor, o formato visual de um caractere pode ser
compartilhado, enquanto posição e conteúdo continuam externos.

## Participantes

- **Flyweight:** contém estado intrínseco compartilhável.
- **Concrete Flyweight:** implementa o comportamento usando estado interno e externo.
- **Flyweight Factory:** cria, armazena e reutiliza instâncias.
- **Context/Client:** mantém o estado extrínseco de cada ocorrência.

## Quando usar

Use após identificar, de preferência por medição, que existem muitas instâncias e
que grande parte de seus dados é repetida, imutável e pode ser separada do contexto.

## Vantagens e limitações

Pode reduzir muito o consumo de memória. O preço é maior complexidade, cálculos ou
consultas adicionais e uma divisão cuidadosa do estado. Flyweights compartilhados
devem ser imutáveis ou seguros para concorrência; caso contrário, um cliente pode
afetar todos os demais.

## Implementação neste projeto

`TreeType` guarda espécie, cor e textura como estado intrínseco imutável.
`PlantedTree` mantém coordenadas extrínsecas e referencia um tipo. `TreeTypeFactory`
reutiliza tipos por meio de um cache. A tela permite plantar até milhares de árvores
e compara a quantidade de contextos com a pequena quantidade de flyweights criados.

### Necessidade atendida

Uma floresta pode conter milhares de árvores, mas espécie, cor e textura se repetem.
Copiar esses dados em cada objeto desperdiçaria memória. O padrão separa o estado
compartilhável e imutável do estado que realmente varia por ocorrência.

### Diagrama de classes

```text
FlyweightExample --> TreeTypeFactory
                           | cache por espécie/cor/textura
                           v
                    TreeType <<Flyweight>>
                    - estado intrínseco
                           ^
                           | compartilhado por muitos
                           |
                    PlantedTree <<Context>>
                    - x, y (extrínseco)

1 TreeType <---------------- N PlantedTree
```

### Responsabilidade e utilidade das classes

- **`TreeType`:** flyweight imutável com os dados pesados/repetidos. Recebe as
  coordenadas externas quando precisa renderizar uma ocorrência.
- **`TreeTypeFactory`:** garante compartilhamento. A chave do cache identifica uma
  combinação intrínseca e `computeIfAbsent` cria no máximo um objeto para ela.
- **`PlantedTree`:** contexto leve que guarda somente posição e referência ao tipo.
- **`FlyweightExample`:** cria muitos contextos e exibe separadamente a contagem de
  árvores e a contagem real de objetos compartilhados.

### Fluxo no exemplo interativo

- O usuário escolhe espécie e quantidade.
- A factory procura ou cria um único `TreeType` para aquela combinação.
- Todas as árvores do lote recebem o mesmo flyweight e coordenadas diferentes.
- As duas contagens tornam a economia observável; limpar contextos não exige recriar
  tipos que continuam disponíveis no cache.

### O que observar na visualização

- Cada árvore desenhada é um `PlantedTree` leve, portanto a floresta cresce com os contexts.
- O cartão `TreeType` cresce somente quando surge uma nova combinação intrínseca.
- `CACHE MISS` mostra a criação do flyweight; `CACHE HIT` mostra a reutilização e a
  identidade Java confirma qual instância está sendo compartilhada.
- Remover a floresta zera contexts, mas preserva o cache para novos plantios.

[Pacote da implementação](../../src/designpatterns/gof/structural/flyweight/implementation)
