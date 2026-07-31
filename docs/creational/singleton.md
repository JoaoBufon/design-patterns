# Singleton

## Intenção

Garantir que uma classe tenha uma única instância no processo e oferecer um ponto
global de acesso a ela.

## Como funciona

A classe impede a construção externa com um construtor privado e controla sua
instância por meio de um método estático. Em Java, uma implementação com `enum` é
simples, segura para threads e resistente à serialização. Outras opções incluem
inicialização imediata, holder estático e inicialização preguiçosa sincronizada.

## Participantes

- **Singleton:** armazena e fornece sua própria instância.
- **Client:** obtém a instância pelo ponto de acesso definido.

## Quando usar

Use com cautela quando existir, por regra do domínio ou da infraestrutura, exatamente
um coordenador compartilhado e quando a identidade única da instância for relevante.
Gerenciadores de recursos estritamente únicos são exemplos possíveis.

## Vantagens e limitações

Controla a instância e pode adiar sua criação. Contudo, introduz estado global,
oculta dependências, dificulta isolamento de testes e pode causar concorrência.
Frameworks de injeção de dependência normalmente oferecem um escopo singleton sem
acoplar os consumidores a um acesso estático. “Uma instância por JVM” também não
significa uma instância em todo um sistema distribuído.

## Implementação neste projeto

`ApplicationSettings` possui construtor privado e usa o idioma *initialization-on-
demand holder*: a classe interna `InstanceHolder` inicializa a instância apenas no
primeiro `getInstance()`, com a segurança de inicialização da JVM. A tela obtém duas
referências, altera o tema por uma e lê pela outra, exibindo também suas identidades
para comprovar que representam o mesmo objeto.

### Necessidade atendida

O exemplo representa configurações que devem possuir uma identidade única dentro da
JVM. Se cada consumidor criasse seu próprio objeto, uma alteração de tema não seria
vista pelos demais. O padrão controla a construção e fornece uma referência comum,
deixando explícito que se trata de estado global e compartilhado.

### Diagrama de classes

```text
SingletonExample --+--> ApplicationSettings.getInstance()
                   |              |
                   +--------------+--> InstanceHolder.INSTANCE
                                      |
                                      v
                             ApplicationSettings
                             - construtor privado
                             - theme
                             - updateCount

Referência A --------------------^---------------- Referência B
                         mesma instância
```

### Responsabilidade e utilidade das classes

- **`ApplicationSettings`:** singleton e dono do estado compartilhado. O construtor
  privado bloqueia instanciação por clientes.
- **`InstanceHolder`:** classe interna carregada somente no primeiro acesso. A
  inicialização de classes da JVM garante publicação segura sem sincronizar a criação.
- **Métodos sincronizados:** protegem leitura e escrita do estado mutável quando a
  mesma instância é acessada por threads diferentes.
- **`SingletonExample`:** obtém duas referências de locais conceitualmente distintos,
  altera por uma e consulta por outra para comprovar identidade e compartilhamento.

### Fluxo no exemplo interativo

- A abertura do painel chama `getInstance()` duas vezes.
- A identidade hexadecimal das referências evidencia que ambas apontam para o mesmo
  objeto.
- Salvar pela referência A altera o estado único e incrementa o contador.
- A leitura pela referência B imediatamente apresenta os mesmos valores.

### O que observar na visualização

- As duas setas `getInstance()` terminam no mesmo cartão central.
- Comparar referências mostra a mesma identidade Java e o resultado de `A == B`.
- Alterar pela referência A muda o estado do cartão único.
- Ler pela referência B recupera tema e contador atualizados, provando o compartilhamento.

[Pacote da implementação](../../src/designpatterns/gof/creational/singleton/implementation)
