# Factory Method

## Intenção

Definir uma operação de criação em uma classe-base e permitir que subclasses
decidam qual classe concreta será instanciada.

## Como funciona

O `Creator` contém a lógica principal e declara um método fábrica que retorna uma
interface de produto. Cada `ConcreteCreator` sobrescreve esse método para fornecer
um produto específico. Assim, a lógica do creator pode chamar o produto sem
depender da implementação concreta. Uma variação comum usa um método fábrica
parametrizado em vez de herança.

## Participantes

- **Product:** interface utilizada pelo código principal.
- **Concrete Product:** implementação específica do produto.
- **Creator:** declara o factory method e contém a lógica que usa o produto.
- **Concrete Creator:** escolhe e cria o produto concreto.

## Quando usar

Use quando uma classe não puder antecipar o tipo exato que precisa criar, quando
subclasses precisarem personalizar parte de um fluxo ou quando a criação direta
com `new` estiver acoplando a regra principal a classes concretas.

## Vantagens e limitações

Aplica o princípio aberto/fechado e concentra a criação em um ponto extensível.
Por outro lado, a versão baseada em herança pode gerar várias subclasses pequenas.
Não deve ser confundido com Abstract Factory: Factory Method costuma criar um tipo
de produto; Abstract Factory cria famílias relacionadas.

## Implementação neste projeto

`NotificationCreator` contém o fluxo comum `notify()` e declara o factory method
`createNotification()`. `EmailNotificationCreator` e `SmsNotificationCreator`
decidem qual produto concreto será criado. Na tela, o usuário escolhe o canal e o
mesmo fluxo envia a mensagem por `EmailNotification` ou `SmsNotification`.

### Necessidade atendida

O processo de validar destinatário, validar mensagem e enviar é estável, mas o tipo
de notificação varia. Instanciar produtos com condicionais dentro desse processo o
acoplaria aos canais existentes. O factory method deixa a criação como ponto de
extensão das subclasses.

### Diagrama de classes

```text
FactoryMethodExample --> NotificationCreator
                              | notify()
                              | createNotification() *
                    +---------+---------+
                    |                   |
EmailNotificationCreator    SmsNotificationCreator
          | cria                     | cria
          v                          v
 EmailNotification             SmsNotification
          ..|> Notification <|..

* factory method sobrescrito pelas subclasses
```

### Responsabilidade e utilidade das classes

- **`NotificationCreator`:** creator abstrato. `notify()` contém validação e fluxo
  comuns; `createNotification()` representa apenas a decisão variável de criação.
- **Creators concretos:** sobrescrevem o factory method e associam o fluxo a um
  produto, sem duplicar as regras de envio do creator base.
- **`Notification`:** contrato do produto usado por `notify()`. Torna o fluxo comum
  indiferente ao canal concreto.
- **`EmailNotification` e `SmsNotification`:** executam o comportamento específico
  de cada produto.
- **`FactoryMethodExample`:** escolhe o creator, não o produto. Em seguida chama o
  mesmo método `notify()` para ambos os canais.

### Fluxo no exemplo interativo

- A seleção do canal determina qual creator concreto será usado.
- `notify()` valida os dados e chama polimorficamente `createNotification()`.
- A subclasse cria o produto apropriado e o creator chama `send()` pelo contrato.
- Um novo canal exige outro produto e creator, mas não altera o fluxo existente.

[Pacote da implementação](../../src/designpatterns/gof/creational/factorymethod/implementation)
