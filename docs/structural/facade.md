# Facade

## Intenção

Oferecer uma interface simples e unificada para um subsistema complexo.

## Como funciona

A `Facade` conhece os componentes do subsistema e coordena uma sequência comum de
operações em poucos métodos de alto nível. Por exemplo, `VideoConverter.convert()`
pode ocultar leitura, codec, áudio e persistência. Os componentes originais
continuam disponíveis para clientes que precisem de controle avançado.

## Participantes

- **Facade:** ponto de entrada simplificado e coordenador do fluxo.
- **Subsystem Classes:** componentes especializados que realizam o trabalho.
- **Client:** usa a facade para os casos mais comuns.

## Quando usar

É útil para reduzir o acoplamento com bibliotecas complexas, definir camadas claras,
encapsular uma sequência frequente ou fornecer uma API pública estável sobre
componentes que podem mudar.

## Vantagens e limitações

Simplifica o uso, reduz dependências e concentra a orquestração. Uma facade não
deve absorver todas as responsabilidades e virar um “objeto Deus”. Ela também não
impede acesso direto ao subsistema por padrão. Ao contrário do Adapter, normalmente
preserva o significado das operações e apenas apresenta uma visão mais conveniente.

## Implementação neste projeto

`Projector`, `SoundSystem` e `StreamingPlayer` representam subsistemas de um cinema
doméstico. `HomeTheaterFacade` coordena a sequência correta para iniciar e encerrar
uma sessão. A interface interativa chama somente `watchMovie()` ou `endMovie()` e
mostra todas as operações internas executadas por essa única chamada.

### Necessidade atendida

Iniciar um filme exige coordenar aparelhos diferentes e respeitar uma ordem. Se cada
cliente conhecesse todos eles, repetiria a orquestração e ficaria acoplado ao
subsistema. A facade oferece casos de uso de alto nível sem remover a autonomia das
classes especializadas.

### Diagrama de classes

```text
FacadeExample --> HomeTheaterFacade
                       | coordena
             +---------+----------+
             |         |          |
             v         v          v
         Projector SoundSystem StreamingPlayer
         <<subsistema>> <<subsistema>> <<subsistema>>

watchMovie() = ligar projetor -> ligar som -> reproduzir
endMovie()   = parar player -> desligar som -> desligar projetor
```

### Responsabilidade e utilidade das classes

- **`Projector`:** subsistema responsável apenas por seu estado de energia.
- **`SoundSystem`:** subsistema que controla ativação e volume, sem conhecer filmes.
- **`StreamingPlayer`:** subsistema que inicia e encerra a mídia atual.
- **`HomeTheaterFacade`:** conhece os três componentes e encapsula as sequências dos
  casos de uso `watchMovie()` e `endMovie()`.
- **`FacadeExample`:** cliente simplificado que depende de um único ponto de entrada.

### Fluxo no exemplo interativo

- O usuário informa o filme e executa uma única operação de início.
- A facade valida a solicitação e chama os subsistemas na ordem necessária.
- A saída revela as várias operações escondidas pela interface simples.
- Encerrar usa outra chamada única e restaura o estado dos três componentes.

### O que observar na visualização

- O cliente possui apenas os botões correspondentes aos métodos da Facade.
- Uma chamada colore três cartões de subsistema na ordem coordenada.
- Cada subsistema continua responsável pelo próprio estado, mostrado em seu cartão.
- O log contrasta a única chamada do cliente com as várias operações internas executadas.

[Pacote da implementação](../../src/designpatterns/gof/structural/facade/implementation)
