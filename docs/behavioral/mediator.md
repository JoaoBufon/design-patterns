# Mediator

## Intenção

Centralizar a comunicação entre vários objetos para que eles não dependam
diretamente uns dos outros.

## Como funciona

Os `Colleagues` notificam o `Mediator` sobre eventos. O mediator conhece as regras
de interação e coordena os demais participantes. Em uma caixa de diálogo, campos e
botões informam mudanças ao mediador, que habilita, limpa ou atualiza outros
componentes sem criar referências cruzadas entre todos eles.

## Participantes

- **Mediator:** contrato das interações coordenadas.
- **Concrete Mediator:** contém as regras de colaboração.
- **Colleague/Component:** participante que se comunica por meio do mediator.

## Quando usar

Use quando muitos componentes estiverem fortemente conectados, quando a lógica de
interação estiver espalhada ou quando os componentes precisarem ser reutilizados
sem suas dependências atuais.

## Vantagens e limitações

Reduz relacionamentos muitos-para-muitos e concentra o fluxo em um local. Porém, o
mediator pode crescer e se tornar um objeto excessivamente complexo. Ele coordena
participantes conhecidos; Observer distribui notificações para interessados sem
que o emissor conheça suas regras.

## Implementação neste projeto

`ChatUser` é um colleague que conhece somente `ChatMediator`. `ChatRoomMediator`
registra usuários, distribui mensagens e mantém a transcrição. A tela escolhe um
remetente e evidencia que as mensagens chegam aos demais sem referências diretas
entre os usuários.

### Necessidade atendida

Cada usuário conversar diretamente com todos os outros criaria uma rede de
dependências muitos-para-muitos. Entrada, saída ou novas regras obrigariam vários
participantes a mudar. O mediator centraliza a topologia e mantém colleagues simples.

### Diagrama de classes

```text
MediatorExample --> ChatRoomMediator ..|> ChatMediator
                          o-- List<ChatUser>
                          o-- transcript
                           /      |      \
                          v       v       v
                       ChatUser ChatUser ChatUser
                          \       |       /
                           +--> ChatMediator

ChatUser.send() --> mediator.send() --> outros ChatUser.receive()
```

### Responsabilidade e utilidade das classes

- **`ChatMediator`:** contrato que desacopla usuários da implementação da sala.
- **`ChatRoomMediator`:** concrete mediator; conhece participantes, distribui e registra mensagens.
- **`ChatUser`:** colleague com caixa de entrada; não guarda referências aos outros usuários.
- **`MediatorExample`:** cria a comunidade e apresenta os efeitos coordenados.

### Fluxo no exemplo interativo

- Construir um usuário o registra no mediator.
- O remetente delega sua mensagem ao contrato do mediator.
- A sala registra e chama `receive()` em todos, exceto no remetente.
- As contagens evidenciam a comunicação sem ligação direta entre colleagues.

### O que observar na visualização

- O remetente fica azul porque chamou somente `mediator.send()`.
- O cartão central fica verde ao registrar e distribuir a mensagem.
- Os demais usuários ficam verdes quando seus métodos `receive()` são chamados.
- A transcrição pertence ao mediator; nenhum usuário chama diretamente outro colleague.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/mediator/implementation)
