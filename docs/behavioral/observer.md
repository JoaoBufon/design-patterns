# Observer

## Intenção

Definir uma dependência um-para-muitos na qual mudanças em um objeto geram
notificações para todos os interessados inscritos.

## Como funciona

O `Subject` mantém uma coleção de observers e oferece operações de inscrição e
remoção. Quando ocorre um evento, percorre a coleção e chama o contrato `Observer`.
Na abordagem **push**, envia os dados na notificação; na abordagem **pull**, informa
apenas o evento e o observer consulta o estado necessário. A política de ordem,
erros e concorrência deve ser explícita.

## Participantes

- **Subject/Publisher:** administra inscrições e publica mudanças.
- **Observer/Subscriber:** contrato de notificação.
- **Concrete Observer:** reage ao evento conforme sua responsabilidade.

## Quando usar

Use quando uma mudança puder interessar a vários consumidores, quando esses
consumidores variarem em execução ou quando o emissor não deva conhecer suas
implementações concretas. Eventos de interface e atualizações de domínio são
exemplos comuns.

## Vantagens e limitações

Desacopla emissor e assinantes e permite inscrições dinâmicas. Pode gerar ordem de
execução implícita, notificações em cascata, vazamento de memória por inscrições não
removidas e dificuldade para tratar falhas. Sistemas distribuídos exigem garantias
adicionais; o Observer em memória, sozinho, não oferece entrega durável.

## Implementação neste projeto

`WeatherStation` é o subject. `CurrentConditionsDisplay` e `StatisticsDisplay`
implementam `WeatherObserver` e reagem de formas diferentes à mesma temperatura.
A tela permite inscrever ou remover cada observer antes da publicação e mostra
somente os consumidores notificados.

### Necessidade atendida

Várias telas reagem à mesma medição, mas a estação não deve conhecer as regras de
cada apresentação nem depender de um conjunto fixo de consumidores. Inscrições
dinâmicas permitem adicionar e remover reações sem modificar o publisher.

### Diagrama de classes

```text
ObserverExample --> WeatherStation <<Subject>>
                         o-- List<WeatherObserver>
                                  |
                       notifica update(temperature)
                         +--------+--------+
                         v                 v
          CurrentConditionsDisplay   StatisticsDisplay
                    ..|> WeatherObserver <|..

attach()/detach() alteram a lista em tempo de execução
```

### Responsabilidade e utilidade das classes

- **`WeatherObserver`:** contrato de notificação que desacopla o subject das reações concretas.
- **`WeatherStation`:** subject; administra inscrições e publica uma fotografia da
  lista para tolerar mudanças durante a notificação.
- **`CurrentConditionsDisplay`:** observer que conserva somente a última temperatura.
- **`StatisticsDisplay`:** observer com estado próprio que acumula quantidade e média.
- **`ObserverExample`:** ativa ou desativa observers e dispara o evento pelo subject.

### Fluxo no exemplo interativo

- As caixas de seleção são traduzidas em `attach()` e `detach()`.
- A estação recebe a nova temperatura e percorre apenas os inscritos.
- Todos recebem a mesma chamada `update()`, mas atualizam estados diferentes.
- A tela consulta cada display para evidenciar reações independentes ao mesmo evento.

### O que observar na visualização

- O cartão azul da estação representa o Subject e mostra o tamanho real de sua lista.
- Marcar ou desmarcar uma inscrição altera imediatamente o cartão do observer.
- Após publicar, verde significa que `update()` foi chamado; cinza informa que o
  observer estava fora da lista e não recebeu a mensagem.
- O log enumera a mudança de estado, a iteração do Subject e cada chamada individual,
  enquanto os cartões mostram reações diferentes ao mesmo valor.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/observer/implementation)
