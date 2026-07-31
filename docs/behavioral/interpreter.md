# Interpreter

## Intenção

Representar a gramática de uma linguagem simples como objetos e interpretar
sentenças dessa linguagem.

## Como funciona

Uma interface `Expression` declara `interpret(context)`. Expressões terminais
representam elementos básicos; expressões não terminais combinam outras expressões
segundo as regras da gramática. A árvore resultante é uma árvore sintática abstrata
avaliada recursivamente em um contexto. Regras de busca e expressões booleanas
pequenas são exemplos adequados.

## Participantes

- **Abstract Expression:** contrato de interpretação.
- **Terminal Expression:** interpreta símbolos elementares.
- **Nonterminal Expression:** combina subexpressões conforme uma regra.
- **Context:** contém variáveis e informações usadas na avaliação.
- **Client:** constrói a árvore da expressão e inicia a interpretação.

## Quando usar

Use para gramáticas pequenas, estáveis e fáceis de representar, quando expressões
precisam virar objetos combináveis. Para linguagens complexas, prefira geradores de
parser ou bibliotecas especializadas.

## Vantagens e limitações

Torna a gramática extensível e cada regra isolada. O número de classes cresce com
a gramática, parsing, precedência e mensagens de erro podem dominar o projeto, e a
avaliação direta pode ser lenta para árvores grandes.

## Implementação neste projeto

A pequena gramática aceita `inteiro ((+|-) inteiro)*`. `NumberExpression` representa
terminais; `AddExpression` e `SubtractExpression` combinam subexpressões.
`ExpressionParser` monta a árvore abstrata e a tela chama `interpret()` para avaliá-la
recursivamente.

### Necessidade atendida

O exemplo precisa representar e executar sentenças de uma linguagem aritmética
pequena. Condicionais soltas misturariam análise e avaliação. Cada regra da
gramática vira uma classe combinável em uma árvore sintática.

### Diagrama de classes

```text
InterpreterExample --> ExpressionParser --> Expression
                                             | interpret()
                          +------------------+------------------+
                          |                  |                  |
                NumberExpression      AddExpression     SubtractExpression
                <<Terminal>>           o-- left/right    o-- left/right

Entrada "10 + 5 - 3":
          Subtract
          /      \
        Add       3
       /   \
     10     5
```

### Responsabilidade e utilidade das classes

- **`Expression`:** expressão abstrata com a operação comum de interpretação.
- **`NumberExpression`:** terminal que representa o menor símbolo avaliável.
- **`AddExpression` e `SubtractExpression`:** não terminais com operandos também do
  tipo `Expression`, formando uma estrutura recursiva.
- **`ExpressionParser`:** reconhece a gramática, valida tokens e constrói a árvore.
- **`InterpreterExample`:** fornece a sentença e solicita a avaliação da raiz.

### Fluxo no exemplo interativo

- O parser cria terminais para os inteiros e combina-os conforme os operadores.
- Cada operador envolve a expressão acumulada e o próximo terminal.
- `interpret()` desce até os números e combina os resultados ao voltar.
- Símbolos fora da gramática produzem uma mensagem de validação.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/interpreter/implementation)
