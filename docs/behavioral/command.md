# Command

## Intenção

Encapsular uma solicitação como objeto, permitindo parametrizar clientes, enfileirar
operações, registrar histórico e implementar desfazer/refazer.

## Como funciona

O `Command` expõe uma operação como `execute()`. Um comando concreto guarda o
`Receiver` e os dados necessários para executar a ação. O `Invoker` dispara o
comando sem conhecer os detalhes. Para desfazer, o comando pode guardar o estado
anterior e implementar `undo()`; comandos compostos formam macros.

## Participantes

- **Command:** contrato da solicitação.
- **Concrete Command:** associa uma ação a um receiver e seus argumentos.
- **Receiver:** sabe realizar o trabalho de domínio.
- **Invoker:** agenda ou dispara o comando.
- **Client:** configura os comandos e suas dependências.

## Quando usar

Use em filas de tarefas, menus, botões, transações, logs de operações e recursos de
undo/redo, especialmente quando quem solicita não deve depender de quem executa.

## Vantagens e limitações

Desacopla invocação e execução e transforma ações em valores armazenáveis e
combináveis. Aumenta o número de classes e exige cuidado com estado, falhas parciais
e persistência. Um Command representa uma ação; Strategy representa uma forma
intercambiável de realizar um cálculo ou comportamento.

## Implementação neste projeto

`TextEditor` é o receiver. `AddTextCommand` e `ClearTextCommand` armazenam o estado
necessário para desfazer suas operações. `CommandInvoker` executa e mantém uma pilha
de comandos. Na tela, adicionar, limpar e desfazer trabalham por objetos Command,
sem o invoker conhecer os detalhes do editor.

### Necessidade atendida

Botões precisam solicitar ações e permitir desfazê-las, mas não deveriam conter a
lógica do editor nem condicionais para reverter cada operação. Transformar a ação
em objeto permite executá-la, nomeá-la e armazená-la uniformemente em um histórico.

### Diagrama de classes

```text
CommandExample --> CommandInvoker
                        o-- Deque<EditorCommand>
                                 |
                  +--------------+-------------+
                  v                            v
           AddTextCommand               ClearTextCommand
                  \                            /
                   +-------> TextEditor <-----+
                             <<Receiver>>

EditorCommand: execute(), undo(), getName()
```

### Responsabilidade e utilidade das classes

- **`EditorCommand`:** contrato que permite ao invoker tratar ações diferentes da
  mesma maneira, inclusive para desfazer.
- **`AddTextCommand`:** guarda texto, receiver e conteúdo anterior para reverter sua execução.
- **`ClearTextCommand`:** encapsula a limpeza e a fotografia necessária para restaurar.
- **`TextEditor`:** receiver que sabe alterar conteúdo, mas não gerencia histórico.
- **`CommandInvoker`:** executa, empilha e desfaz comandos polimorficamente.
- **`CommandExample`:** cliente que transforma cliques em comandos concretos.

### Fluxo no exemplo interativo

- “Adicionar” ou “Limpar” cria um comando com o receiver atual.
- O invoker chama `execute()` e armazena o objeto na pilha.
- “Desfazer” recupera o último comando sem testar seu tipo.
- O próprio comando restaura o estado capturado antes da execução.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/command/implementation)
