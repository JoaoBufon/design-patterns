# Adapter

## Intenção

Converter a interface de uma classe para outra interface esperada pelo cliente,
permitindo a colaboração entre componentes que seriam incompatíveis.

## Como funciona

O `Adapter` implementa a interface `Target` conhecida pelo cliente e mantém uma
referência para o `Adaptee`, componente que possui uma interface diferente. Ao
receber uma chamada, traduz argumentos, delega o trabalho e, se necessário,
converte o resultado. Em Java, a composição costuma ser preferível ao adapter por
herança porque funciona com mais tipos e reduz o acoplamento.

## Participantes

- **Target:** interface requerida pelo cliente.
- **Adaptee:** serviço existente com interface incompatível.
- **Adapter:** traduz as chamadas entre os dois contratos.
- **Client:** usa o contrato `Target` sem conhecer a adaptação.

## Quando usar

Use ao integrar código legado, bibliotecas externas ou APIs cujos contratos não
podem ser alterados. Também é útil para manter detalhes de conversão fora da regra
de negócio.

## Vantagens e limitações

Reaproveita componentes existentes e isola a incompatibilidade em uma classe. Uma
adaptação com muitas diferenças semânticas pode se tornar complexa; se os contratos
representarem conceitos realmente distintos, apenas renomear métodos não resolve.
Adapter muda a interface para o cliente; Facade simplifica uma interface existente.

## Implementação neste projeto

A tela de pagamento conhece `PaymentProcessor`, que trabalha com valores decimais
em reais. `LegacyPaymentService` é um serviço existente que aceita apenas centavos.
`LegacyPaymentAdapter` converte o valor, delega a transação e devolve o resultado no
contrato esperado, sem modificar o serviço legado.

### Necessidade atendida

O checkout trabalha com valores decimais em reais, enquanto uma integração antiga
aceita inteiros em centavos e possui outro nome de operação. Alterar o checkout ou o
serviço legado aumentaria o acoplamento. O adapter cria uma fronteira de tradução
entre contratos que representam a mesma operação com interfaces incompatíveis.

### Diagrama de classes

```text
AdapterExample --> PaymentProcessor <<Target>>
                         ^
                         | implementa
                LegacyPaymentAdapter
                         | contém/delega
                         v
                LegacyPaymentService <<Adaptee>>

processPayment(double reais)
          --> converte --> executeTransaction(int centavos)
```

### Responsabilidade e utilidade das classes

- **`PaymentProcessor`:** target esperado pelo cliente moderno. Mantém o checkout
  estável e expressa os dados na unidade usada pela aplicação.
- **`LegacyPaymentService`:** adaptee existente. Simula uma dependência que não pode
  ser alterada e cuja operação exige centavos.
- **`LegacyPaymentAdapter`:** implementa o target por composição. Valida o valor,
  converte reais em centavos e delega ao adaptee.
- **`AdapterExample`:** conhece apenas `PaymentProcessor` durante o processamento;
  exibe a conversão apenas para tornar o trabalho do adapter didaticamente visível.

### Fluxo no exemplo interativo

- O usuário fornece um valor em reais e o cliente chama `processPayment()`.
- O adapter converte o valor decimal para centavos com arredondamento controlado.
- A chamada incompatível é traduzida para `executeTransaction()`.
- O resultado legado retorna pelo contrato moderno sem contaminar o cliente.

### O que observar na visualização

- O cliente chama o contrato `PaymentProcessor` em reais.
- O cartão amarelo do Adapter mostra a conversão do valor e a troca do nome da operação.
- O Adaptee recebe somente `executeTransaction(int centavos)`, seu contrato original.
- As duas setas deixam claro que o Adapter está entre os componentes, não dentro deles.

[Pacote da implementação](../../src/designpatterns/gof/structural/adapter/implementation)
