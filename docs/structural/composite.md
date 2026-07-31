# Composite

## Intenção

Compor objetos em estruturas de árvore e permitir que clientes tratem objetos
individuais e grupos de objetos de maneira uniforme.

## Como funciona

Uma interface `Component` define operações comuns. O `Leaf` executa a operação
diretamente; o `Composite` mantém filhos do tipo `Component` e combina ou propaga
as operações. Assim, o cliente pode chamar o mesmo método em um arquivo ou em uma
pasta inteira, por exemplo, sem testar o tipo de cada elemento.

## Participantes

- **Component:** contrato comum de folhas e composições.
- **Leaf:** elemento sem filhos.
- **Composite:** elemento que contém e coordena outros componentes.
- **Client:** trabalha com toda a árvore pelo contrato comum.

## Quando usar

Use para representar hierarquias parte-todo, como menus, documentos, sistemas de
arquivos, componentes gráficos ou estruturas organizacionais, especialmente quando
operações recursivas devem ser transparentes ao cliente.

## Vantagens e limitações

Simplifica travessias e permite inserir novos tipos de componente. O contrato comum
pode ficar genérico demais, e às vezes é difícil restringir quais filhos são
válidos em cada composite. Deve-se definir com cuidado quem controla os filhos e
como ciclos acidentais são impedidos.

## Implementação neste projeto

`FileSystemNode` define tamanho e impressão para toda a árvore. `FileItem` é uma
folha; `Directory` é o composite que contém arquivos ou outros diretórios. A tela
adiciona arquivos em níveis diferentes e solicita tamanho e representação apenas à
raiz, que combina recursivamente o resultado de todos os componentes.

### Necessidade atendida

Arquivos individuais e diretórios precisam participar das mesmas operações, embora
diretórios contenham outros elementos. Sem Composite, o cliente testaria tipos e
escreveria recursão própria. Um contrato único permite pedir tamanho ou impressão a
qualquer nó e deixa a composição responsável por percorrer seus filhos.

### Diagrama de classes

```text
                    FileSystemNode <<Component>>
                    | getSizeBytes()
                    | print(indent)
                       ^           ^
                       |           |
             FileItem <<Leaf>>   Directory <<Composite>>
                                  o-- List<FileSystemNode>
                                           |
                                           +-- arquivos
                                           +-- diretórios

CompositeExample --> Directory raiz
```

### Responsabilidade e utilidade das classes

- **`FileSystemNode`:** component que torna folhas e composições substituíveis para
  todas as operações relevantes ao exemplo.
- **`FileItem`:** leaf sem filhos. Retorna seu próprio tamanho e uma única linha na
  representação da árvore.
- **`Directory`:** composite que administra filhos. Soma tamanhos e chama `print()`
  recursivamente usando apenas o contrato comum.
- **`CompositeExample`:** monta uma árvore e interage somente com diretórios de
  destino e com a raiz; não implementa a recursão.

### Fluxo no exemplo interativo

- A árvore começa com um arquivo na raiz e um subdiretório.
- O usuário insere novas folhas em qualquer um dos dois níveis.
- A tela solicita `print()` e `getSizeBytes()` somente à raiz.
- Cada composite combina seus filhos, de modo que uma mudança profunda atualiza
  automaticamente o resultado total.

[Pacote da implementação](../../src/designpatterns/gof/structural/composite/implementation)
