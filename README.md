# Design Patterns em Java

Projeto de estudos dos **23 padrões de projeto GoF (Gang of Four)**, usando Java 11.

## Organização

Os padrões estão agrupados conforme a classificação original do GoF:

```text
src/designpatterns/gof/
├── creational/                 # Padrões criacionais
│   └── <pattern>/
│       ├── implementation/     # Participantes e lógica do padrão
│       └── example/            # Cenário executável que usa o padrão
├── structural/                 # Padrões estruturais
│   └── <pattern>/
│       ├── implementation/
│       └── example/
└── behavioral/                 # Padrões comportamentais
    └── <pattern>/
        ├── implementation/
        └── example/
```

O pacote `implementation` deve conter apenas os participantes do padrão. O pacote
`example` representa um problema concreto, instancia os participantes e demonstra
o resultado, preferencialmente por meio de uma classe `Example` com método `main`.

Cada padrão também possui um documento em `docs/` com sua intenção, funcionamento,
participantes, indicações de uso, vantagens e limitações. Os nomes abaixo levam
diretamente a esses materiais.

## Aplicação Swing

Execute a classe
`designpatterns.gof.ui.DesignPatternsApplication` como uma aplicação Java. A janela
apresenta os 23 padrões em um menu lateral, agrupados por categoria. Ao selecionar
um padrão, são disponibilizadas três áreas:

1. **Explicação:** renderiza o documento Markdown do padrão dentro da aplicação.
2. **Como foi implementado:** informa o pacote Java e descreve os participantes do
   exemplo registrado. A seção inclui necessidade atendida, diagrama de classes,
   responsabilidade e utilidade de cada classe e o fluxo completo da interação.
3. **Exemplo interativo:** apresenta o painel Swing que utiliza a implementação.

Os exemplos são conectados ao menu por `PatternExampleRegistry`. Cada exemplo deve
implementar `PatternExample` e ser registrado com o mesmo identificador usado pelo
catálogo:

```java
PatternExampleRegistry registry = new PatternExampleRegistry();
registry.register("strategy", StrategyExamplePanel::new);
```

Essa separação mantém a navegação independente das implementações. Enquanto um
exemplo ainda não estiver registrado, sua rota continuará mostrando a teoria e
indicará que o painel interativo está em preparação.

Nos exemplos em que a colaboração é o aspecto central, cartões de estado, cores
acompanhadas de texto, setas e logs mostram quais objetos foram chamados, quais foram
ignorados e como o estado mudou, em vez de apresentar somente o resultado final.

### Exemplos interativos disponíveis

- **Criacionais:** Abstract Factory, Builder, Factory Method, Prototype e Singleton.
- **Estruturais:** Adapter, Bridge, Composite, Decorator, Facade, Flyweight e Proxy.
- **Comportamentais:** Chain of Responsibility, Command, Interpreter, Iterator,
  Mediator, Memento, Observer, State, Strategy, Template Method e Visitor.

## Os 23 padrões

### Criacionais (5)

1. [Abstract Factory](docs/creational/abstract-factory.md) (`abstractfactory`)
2. [Builder](docs/creational/builder.md) (`builder`)
3. [Factory Method](docs/creational/factory-method.md) (`factorymethod`)
4. [Prototype](docs/creational/prototype.md) (`prototype`)
5. [Singleton](docs/creational/singleton.md) (`singleton`)

### Estruturais (7)

1. [Adapter](docs/structural/adapter.md) (`adapter`)
2. [Bridge](docs/structural/bridge.md) (`bridge`)
3. [Composite](docs/structural/composite.md) (`composite`)
4. [Decorator](docs/structural/decorator.md) (`decorator`)
5. [Facade](docs/structural/facade.md) (`facade`)
6. [Flyweight](docs/structural/flyweight.md) (`flyweight`)
7. [Proxy](docs/structural/proxy.md) (`proxy`)

### Comportamentais (11)

1. [Chain of Responsibility](docs/behavioral/chain-of-responsibility.md) (`chainofresponsibility`)
2. [Command](docs/behavioral/command.md) (`command`)
3. [Interpreter](docs/behavioral/interpreter.md) (`interpreter`)
4. [Iterator](docs/behavioral/iterator.md) (`iterator`)
5. [Mediator](docs/behavioral/mediator.md) (`mediator`)
6. [Memento](docs/behavioral/memento.md) (`memento`)
7. [Observer](docs/behavioral/observer.md) (`observer`)
8. [State](docs/behavioral/state.md) (`state`)
9. [Strategy](docs/behavioral/strategy.md) (`strategy`)
10. [Template Method](docs/behavioral/template-method.md) (`templatemethod`)
11. [Visitor](docs/behavioral/visitor.md) (`visitor`)

## Convenções para cada estudo

- Use nomes em inglês no código, acompanhando a terminologia GoF.
- Mantenha a implementação independente da classe de demonstração.
- Inclua no exemplo um problema pequeno e reconhecível.
- Atualize o documento do padrão quando uma decisão importante surgir durante a
  implementação; use `package-info.java` para explicar o papel dos pacotes.
- Evite misturar mais de um padrão no mesmo exemplo até que o exemplo básico esteja
  claro.
