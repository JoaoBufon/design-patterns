# Proxy

## Intenção

Fornecer um substituto com a mesma interface de um objeto para controlar o acesso
a ele.

## Como funciona

O cliente depende da interface `Subject`. O `Proxy` implementa essa interface,
controla uma referência ao `RealSubject` e decide quando ou como delegar. Um proxy
pode criar o objeto real sob demanda, verificar permissões, acessar um serviço
remoto, manter cache ou registrar chamadas sem mudar o cliente.

## Participantes

- **Subject:** contrato comum ao proxy e ao objeto real.
- **Real Subject:** objeto que executa o trabalho efetivo.
- **Proxy:** controla o ciclo de acesso e delega quando apropriado.
- **Client:** utiliza ambos pelo mesmo contrato.

## Quando usar

Use para inicialização preguiçosa (virtual proxy), comunicação remota, autorização
(protection proxy), cache ou instrumentação transparente de uma dependência.

## Vantagens e limitações

Adiciona controles sem alterar o serviço e pode adiar operações caras. Entretanto,
introduz indireção, pode aumentar a latência e precisa preservar corretamente o
contrato do objeto real. Falhas remotas, cache desatualizado e concorrência não
devem ser escondidos de modo enganoso. Proxy controla acesso; Decorator adiciona
responsabilidades funcionais.

## Implementação neste projeto

`Image` é o contrato comum de `RealImage` e `ImageProxy`. O proxy começa armazenando
apenas o nome do arquivo e cria a imagem real somente na primeira chamada a
`display()`. A tela permite repetir a operação e mostra quando ocorreu o carregamento
preguiçoso e quando a instância já carregada foi reutilizada.

### Necessidade atendida

Carregar uma imagem pode ser caro, mas muitas imagens listadas talvez nunca sejam
exibidas. O cliente ainda precisa de um objeto com a interface correta antes do
carregamento. Um virtual proxy ocupa o lugar do objeto real e controla o momento em
que o custo será pago.

### Diagrama de classes

```text
                    Image <<Subject>>
                    | display()
                       ^        ^
                       |        |
             ImageProxy       RealImage
             - fileName       - fileName
             - realImage o----> objeto caro
                       |
ProxyExample ----------+
       cliente usa sempre o contrato Image
```

### Responsabilidade e utilidade das classes

- **`Image`:** subject comum que torna proxy e objeto real substituíveis para o
  cliente.
- **`RealImage`:** real subject que representa o recurso caro já carregado.
- **`ImageProxy`:** armazena metadados baratos, cria `RealImage` sob demanda e mantém
  a referência para reutilização nas chamadas posteriores.
- **`ProxyExample`:** cria o substituto, consulta seu estado e repete `display()` para
  revelar a diferença entre primeiro acesso e acessos seguintes.

### Fluxo no exemplo interativo

- “Criar proxy” instancia apenas `ImageProxy`; `isLoaded()` permanece falso.
- A primeira exibição detecta a ausência do real subject e o constrói.
- O proxy delega `display()` para `RealImage` e conserva a referência.
- Novas exibições ignoram a criação e reutilizam o mesmo objeto real.

### O que observar na visualização

- Criar `ImageProxy` mantém `RealImage` cinza e inexistente.
- A primeira chamada deixa o Proxy amarelo porque ele paga o custo de criação preguiçosa.
- O cartão do Real Subject aparece somente quando `display()` realmente é necessário.
- Na segunda chamada, o Proxy fica verde e o log informa que a referência existente foi reutilizada.

[Pacote da implementação](../../src/designpatterns/gof/structural/proxy/implementation)
