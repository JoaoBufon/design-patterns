# Prototype

## Intenção

Criar novos objetos copiando uma instância existente, chamada protótipo, sem
depender da classe concreta durante a criação.

## Como funciona

O protótipo expõe uma operação como `copy()`. A implementação cria outra instância
com o mesmo estado. Uma cópia **rasa** reaproveita as referências internas; uma
cópia **profunda** também copia os objetos mutáveis referenciados. Essa decisão é
parte essencial do contrato. Um registro de protótipos pode armazenar modelos
prontos e devolvê-los por nome.

## Participantes

- **Prototype:** contrato de cópia.
- **Concrete Prototype:** sabe copiar seu próprio estado.
- **Prototype Registry (opcional):** cataloga protótipos reutilizáveis.
- **Client:** solicita uma cópia e a personaliza.

## Quando usar

É útil quando construir um objeto é caro, quando muitas instâncias começam com uma
configuração semelhante ou quando o tipo concreto só é conhecido em tempo de
execução. Também pode substituir hierarquias de fábricas para configurações
predefinidas.

## Vantagens e limitações

Reduz o custo de inicialização e permite cadastrar novos modelos dinamicamente. A
dificuldade está em copiar corretamente grafos com referências compartilhadas,
ciclos, recursos externos ou campos que não devem ser duplicados. Em Java, um
método explícito costuma expressar melhor o contrato do que `Cloneable`.

## Implementação neste projeto

`DocumentTemplate` implementa `Prototype<DocumentTemplate>` e usa um construtor de
cópia privado. A lista mutável de seções recebe uma nova instância, evitando que o
clone altere o modelo original. A tela oferece modelos de currículo e relatório;
o usuário clona um deles, muda o título e adiciona uma seção para comparar os dois.

### Necessidade atendida

Os documentos começam com estruturas prontas que podem ser caras ou trabalhosas de
montar repetidamente. O cliente também não deveria conhecer todos os detalhes da
construção. Copiar um modelo existente oferece um novo ponto de partida, desde que
o estado mutável não permaneça compartilhado por acidente.

### Diagrama de classes

```text
Prototype<T>
   | copy(): T
   ^
   | implementa
DocumentTemplate
   | title
   | sections: List<String>
   | copy() --> new DocumentTemplate(this)
   ^
   | clona e personaliza
PrototypeExample
```

### Responsabilidade e utilidade das classes

- **`Prototype<T>`:** contrato genérico que informa ao cliente que o objeto sabe
  produzir uma cópia de seu próprio tipo.
- **`DocumentTemplate`:** protótipo concreto e produto copiado. Centraliza quais
  campos precisam participar da cópia.
- **Construtor de cópia privado:** replica o título e cria outra lista para as seções.
  Essa cópia defensiva impede mudanças no clone de vazarem para o modelo original.
- **`PrototypeExample`:** funciona como um pequeno registro de protótipos nomeados e
  pede `copy()` sem reconstruir manualmente todas as seções.

### Fluxo no exemplo interativo

- O usuário escolhe um modelo já configurado no registro.
- A tela chama `copy()` e recebe outro `DocumentTemplate` com lista independente.
- Apenas a cópia recebe novo título e seção adicional.
- Original e cópia são exibidos juntos para tornar a independência observável.

[Pacote da implementação](../../src/designpatterns/gof/creational/prototype/implementation)
