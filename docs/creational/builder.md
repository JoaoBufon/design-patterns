# Builder

## Intenção

Construir um objeto complexo passo a passo, separando o processo de construção da
representação final. O mesmo processo pode produzir diferentes configurações ou
representações do objeto.

## Como funciona

O `Builder` oferece operações para configurar as partes do produto e normalmente
devolve o próprio builder para permitir chamadas encadeadas. Ao final, `build()`
valida os dados e entrega o objeto pronto. Opcionalmente, um `Director` guarda uma
sequência conhecida de etapas, como a criação das versões básica e premium de um
produto.

## Participantes

- **Builder:** define as etapas disponíveis para a construção.
- **Concrete Builder:** armazena o estado temporário e monta o produto.
- **Product:** objeto complexo produzido.
- **Director (opcional):** executa uma sequência de construção.
- **Client:** escolhe o builder e fornece os dados necessários.

## Quando usar

É apropriado para objetos com muitos parâmetros, especialmente opcionais, para
objetos imutáveis e para construções que precisam de validação antes da criação.
Também evita construtores telescópicos com diversas combinações de argumentos.

## Vantagens e limitações

Torna a criação legível, permite validar o objeto em um único ponto e mantém o
produto consistente. O custo é a inclusão de mais uma classe e algum código
repetitivo; para objetos simples, um construtor ou método fábrica pode bastar.

## Implementação neste projeto

`Computer` é o produto imutável. `ComputerBuilder` oferece etapas fluentes para
processador, memória, armazenamento, GPU e sistema operacional. O método `build()`
valida a configuração antes de criar o produto. A tela permite variar cada opção e
mostra o computador resultante, sem utilizar um construtor com muitos parâmetros.

### Necessidade atendida

Um computador possui vários dados obrigatórios e opcionais. Um construtor posicional
seria difícil de ler, permitiria argumentos trocados e poderia criar objetos
incompletos. O builder acumula as escolhas, valida o conjunto e só então cria o
produto imutável.

### Diagrama de classes

```text
BuilderExample --> ComputerBuilder
                       | processor(...)
                       | memoryGb(...)
                       | storageGb(...)
                       | dedicatedGpu(...)
                       | operatingSystem(...)
                       | build()
                       v
                   Computer
            <<produto imutável>>
```

### Responsabilidade e utilidade das classes

- **`ComputerBuilder`:** mantém o estado temporário da construção. Seus métodos
  fluentes nomeiam cada parâmetro e devolvem o próprio builder para encadeamento.
- **`ComputerBuilder.build()`:** é a fronteira de consistência. Verifica processador,
  memória, armazenamento e sistema antes de chamar o construtor do produto.
- **`Computer`:** produto final imutável. Seu construtor tem acesso de pacote, de
  modo que consumidores comuns precisam passar pelo processo controlado do builder.
- **`BuilderExample`:** traduz cada controle Swing em uma etapa do builder e exibe o
  produto somente depois que `build()` conclui a validação.

### Fluxo no exemplo interativo

- O usuário configura cinco propriedades sem precisar conhecer a ordem de parâmetros.
- Cada seleção alimenta um método fluentemente encadeado de `ComputerBuilder`.
- `build()` valida a configuração completa e cria uma única instância de `Computer`.
- Se uma regra falhar, o produto não nasce parcialmente configurado e a tela mostra
  a mensagem da validação.

[Pacote da implementação](../../src/designpatterns/gof/creational/builder/implementation)
