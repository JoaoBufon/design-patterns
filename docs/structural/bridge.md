# Bridge

## Intenção

Separar uma abstração de sua implementação para que as duas dimensões possam
evoluir independentemente, evitando uma explosão de subclasses.

## Como funciona

A hierarquia de `Abstraction` mantém uma referência para uma interface
`Implementation`. As abstrações refinadas descrevem o que o cliente pode fazer,
enquanto implementações concretas realizam o trabalho específico de uma plataforma
ou tecnologia. Por exemplo, tipos de controle remoto podem variar sem serem
multiplicados por cada modelo de dispositivo controlado.

## Participantes

- **Abstraction:** API de alto nível usada pelo cliente.
- **Refined Abstraction:** variação da abstração.
- **Implementation:** contrato das operações de baixo nível.
- **Concrete Implementation:** implementação para uma plataforma ou variante.

## Quando usar

É indicado quando há duas dimensões independentes de variação, quando uma abstração
deve trocar de implementação em execução ou quando detalhes de plataforma não
devem aparecer para o cliente.

## Vantagens e limitações

Evita combinações de subclasses, favorece composição e permite evolução separada.
Em um domínio pequeno, a indireção adicional pode tornar o código mais difícil de
navegar. Diferentemente do Adapter, normalmente o Bridge é planejado desde o
início para separar dimensões; o Adapter integra contratos já incompatíveis.

## Implementação neste projeto

`Device` é o lado da implementação, com as variantes `Television` e `Radio`.
`RemoteControl` é a abstração ligada a um `Device`, e `AdvancedRemoteControl` adiciona
a operação de mudo. Na tela, o mesmo controle liga e ajusta qualquer dispositivo,
demonstrando que as duas hierarquias variam independentemente.

### Necessidade atendida

Existem duas dimensões de variação: tipos de controle e tipos de dispositivo. Usar
somente herança exigiria classes como controle avançado de TV e controle avançado de
rádio, multiplicando combinações. A ponte conecta as duas hierarquias por composição
para que cada lado cresça sem duplicar o outro.

### Diagrama de classes

```text
                 Abstração                         Implementação
RemoteControl -------------------------------> Device
     ^                                         /     \
     | herda                                  /       \
AdvancedRemoteControl                   Television   Radio
     | mute()                                 |        |
     +---------------- delega operações -------+--------+

BridgeExample --> AdvancedRemoteControl(Device escolhido)
```

### Responsabilidade e utilidade das classes

- **`Device`:** implementor. Define operações de baixo nível que qualquer aparelho
  precisa fornecer ao lado da abstração.
- **`Television` e `Radio`:** implementações concretas com estado independente de
  energia e volume.
- **`RemoteControl`:** abstração que expressa ações de usuário e as traduz em chamadas
  ao `Device` guardado pela ponte.
- **`AdvancedRemoteControl`:** abstração refinada. Adiciona `mute()` sem criar uma
  versão diferente para cada dispositivo.
- **`BridgeExample`:** monta a ponte em execução ao injetar o dispositivo selecionado.

### Fluxo no exemplo interativo

- A seleção cria uma implementação `Television` ou `Radio`.
- Essa implementação é fornecida ao mesmo `AdvancedRemoteControl`.
- Os botões chamam a abstração, que delega energia e volume pela interface `Device`.
- Trocar o aparelho substitui somente um lado da ponte; os controles não mudam.

### O que observar na visualização

- O cartão esquerdo permanece `AdvancedRemoteControl` ao trocar televisão por rádio.
- O cartão direito muda de implementação e mantém o estado específico do aparelho.
- Cada botão entra pela Abstraction e atravessa a referência `Device` indicada pela seta.
- O log confirma que as duas hierarquias variam sem multiplicar subclasses combinadas.

[Pacote da implementação](../../src/designpatterns/gof/structural/bridge/implementation)
