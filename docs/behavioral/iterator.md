# Iterator

## Intenção

Percorrer os elementos de uma coleção sequencialmente sem expor sua representação
interna.

## Como funciona

O iterator mantém o estado da travessia, como posição atual, e oferece operações
para verificar e obter o próximo elemento. A coleção cria um iterator adequado à
sua estrutura. Iterators diferentes podem percorrer a mesma coleção em ordens
distintas. Em Java, os contratos `Iterable<T>` e `Iterator<T>` permitem integração
direta com o `for-each`.

## Participantes

- **Iterator:** contrato de navegação.
- **Concrete Iterator:** controla o estado da travessia.
- **Aggregate/Iterable:** contrato da coleção iterável.
- **Concrete Aggregate:** fornece o iterator sem revelar sua estrutura.

## Quando usar

Use quando o cliente precisar navegar por uma coleção sem conhecer seus detalhes,
quando existirem várias formas de travessia ou quando a lógica de navegação não
dever ficar na regra de negócio.

## Vantagens e limitações

Uniformiza a navegação e permite travessias simultâneas e especializadas. Pode ser
excesso para coleções simples já atendidas pela biblioteca padrão. Também é preciso
definir o comportamento quando a coleção muda durante a iteração, como ocorre com
iterators fail-fast.

## Implementação neste projeto

`BookCollection` implementa `Iterable<Book>` sem expor sua lista. Cada chamada a
`iterator()` cria um `BookIterator` com posição e fotografia próprias. A tela avança
com `hasNext()` e `next()` e pode reiniciar a travessia criando outro iterator
independente.

### Necessidade atendida

O cliente precisa percorrer livros sem acessar índices ou a lista interna. A posição
da navegação também não pertence à coleção, pois podem existir várias travessias
simultâneas. O iterator encapsula esse estado transitório.

### Diagrama de classes

```text
IteratorExample --> BookCollection <<Iterable<Book>>
                         o-- List<Book> (privada)
                         | iterator()
                         v
                    BookIterator <<Iterator<Book>>
                    - snapshot
                    - position
                    | hasNext(), next()
                         |
                         v
                        Book
```

### Responsabilidade e utilidade das classes

- **`Book`:** elemento imutável retornado durante a travessia.
- **`BookCollection`:** aggregate que administra elementos e preserva a representação interna.
- **`BookIterator`:** concrete iterator com fotografia e posição próprias.
- **`IteratorExample`:** cliente que usa `Iterator<Book>` sem índices ou conhecimento da lista.

### Fluxo no exemplo interativo

- Reiniciar solicita um novo iterator na posição zero.
- “Próximo” consulta `hasNext()` antes de obter o elemento com `next()`.
- A posição avança dentro do iterator, não dentro de `BookCollection`.
- Ao final, o cliente detecta o término sem acessar a estrutura concreta.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/iterator/implementation)
