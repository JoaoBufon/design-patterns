# Template Method

## Intenção

Definir o esqueleto de um algoritmo em uma classe-base, permitindo que subclasses
personalizem etapas específicas sem alterar a sequência geral.

## Como funciona

O template method, geralmente `final`, chama operações em uma ordem fixa. Algumas
etapas já possuem implementação, outras são abstratas e **hooks** opcionais permitem
ajustes pontuais. Em um importador, abrir, ler, validar e salvar podem formar o
fluxo, enquanto subclasses especializam a leitura de CSV ou JSON.

## Participantes

- **Abstract Class:** contém o template method e declara as etapas variáveis.
- **Concrete Class:** implementa ou sobrescreve etapas permitidas.
- **Hook (opcional):** extensão com comportamento padrão ou vazio.

## Quando usar

Use quando diferentes processos compartilharem uma sequência estável, quando a
duplicação estiver nas etapas comuns ou quando extensões precisarem ocorrer apenas
em pontos controlados.

## Vantagens e limitações

Reutiliza o fluxo comum e protege sua ordem. Baseia-se em herança, cria acoplamento
com a classe-base e pode violar substituição se subclasses quebrarem expectativas.
Muitos hooks tornam o fluxo difícil de entender. Strategy troca todo ou parte do
algoritmo por composição; Template Method varia etapas por herança.

## Implementação neste projeto

`ReportGenerator.generate()` é final e fixa validação, cabeçalho, corpo e rodapé.
`CsvReportGenerator` e `HtmlReportGenerator` especializam apenas as etapas de
formatação. A tela escolhe a subclasse e produz representações diferentes mantendo
exatamente a mesma sequência do algoritmo.

### Necessidade atendida

Relatórios CSV e HTML seguem validação e sequência idênticas, mas formatam cada etapa
de modo diferente. Duplicar o fluxo nas subclasses permitiria divergências. O
template method fixa o algoritmo e oferece somente pontos controlados de extensão.

### Diagrama de classes

```text
TemplateMethodExample --> ReportGenerator <<Abstract Class>>
                              | generate() final
                              | validate() fixa
                              | formatHeader() *
                              | formatBody() *
                              | formatFooter() hook
                         +----+----+
                         |         |
              CsvReportGenerator HtmlReportGenerator

generate = validate -> header -> body -> footer
```

### Responsabilidade e utilidade das classes

- **`ReportGenerator`:** classe abstrata que protege a ordem com `generate()` final,
  reutiliza validação e declara as etapas variáveis.
- **`formatFooter()`:** hook com implementação padrão; subclasses podem alterá-lo sem
  controlar o fluxo completo.
- **`CsvReportGenerator`:** fornece etapas com delimitadores e total em CSV.
- **`HtmlReportGenerator`:** fornece marcação HTML e escapa dados de entrada.
- **`TemplateMethodExample`:** escolhe a subclasse, mas sempre chama `generate()`.

### Fluxo no exemplo interativo

- A tela transforma as linhas do usuário em uma lista de itens.
- O template method valida título e conteúdo antes de qualquer formatação.
- Chamadas polimórficas executam cabeçalho, corpo e rodapé na ordem fixa.
- Mudar o formato troca somente as implementações das etapas permitidas.

[Pacote da implementação](../../src/designpatterns/gof/behavioral/templatemethod/implementation)
