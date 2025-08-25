# Padrões de Projeto em Java - GoF

Implementações dos **padrões de projeto** da _GoF em Java_, com foco em exemplos práticos, código limpo e testes automatizados.  
Cada padrão é acompanhado de uma explicação sobre seu propósito, problema que resolve, como funciona e um exemplo funcional.  

Este repositório serve como material de estudo e referência para desenvolvedores que desejam aplicar boas práticas de design orientado a objetos em projetos Java.

---


## ✅ Design patterns implementados

Atualmente, o projeto possui implementações dos seguintes padrões da GoF:

### Creational Patterns
- Singleton
- Builder

### Structural Patterns
- Facade

### Behavioral Patterns
- Observer
- Strategy
- Command

> Todas as implementações incluem testes automatizados que demonstram e validam seu comportamento.


---


## 🔨 Creational Patterns

Esses padrões fornecem vários mecanismos de **criação de objetos**, o que aumenta a _flexibilidade_ e a _reutilização do código_ existente.


### 🔁 Singleton

#### O que é?
O padrão **Singleton** garante que uma classe tenha apenas **uma instância** e fornece um ponto de acesso global a ela.

#### Qual problema resolve?
Em determinadas situações, é necessário controlar o acesso a um único recurso compartilhado, evitando múltiplas instâncias que poderiam causar inconsistências.

#### Como ele resolve?
Restringe o construtor da classe e fornece um método estático que retorna sempre a mesma instância, criando-a apenas na primeira vez que for chamada.
Neste projeto, foram implementadas três variações:

- **Lazy Initialization:** instância criada sob demanda.
- **Eager Initialization:** instância criada na inicialização da classe.
- **Holder:** usa uma classe interna para garantir *lazy loading* com segurança em ambiente multithread.

#### Exemplos de uso
- Logger
- Gerenciador de conexão com banco de dados
- Gerenciador de configuração

#### Exemplo implementado
Um gerenciador de logs simples inspirado em frameworks de logging, com suporte a diferentes níveis de log (`info`, `warn`, `error`, `debug`).  
A classe possui uma única instância acessível globalmente.


---


### 🧱 Builder

#### O que é?
O padrão **Builder** permite construir objetos complexos **passo a passo**, separando a lógica de construção da representação final do objeto.

#### Qual problema resolve?
Quando um objeto tem muitos atributos opcionais ou complexidade de construção, o uso de construtores tradicionais ou sobrecarga de construtores se torna confuso e pouco legível.

#### Como ele resolve?
Define uma classe auxiliar (`Builder`) com métodos para configurar os atributos do objeto de forma encadeada e clara, e um método final (`build()`) para criar a instância pronta.

#### Exemplos de uso
- Construção de objetos com muitos parâmetros opcionais: DTOs, entidades
- Construção de consultas SQL ou filtros dinâmicos
- Construção de configurações para APIs ou bibliotecas: HttpClient, builders do Spring
- Criação de documentos ou relatórios com partes opcionais: cabeçalho, rodapé, corpo
- Montagem de formulários dinâmicos ou interfaces de usuário configuráveis

#### Exemplo implementado
Uma classe `Person` com o campo `name` como obrigatório e os demais campos opcionais.  
O padrão Builder facilita a criação de objetos sem a necessidade de múltiplos construtores sobrecarregados.


---


## 🧱 Structural Patterns

Esses padrões explicam como montar **objetos e classes** em estruturas maiores, mantendo essas estruturas _flexíveis_ e _eficientes_.


### 🎮 Facade

#### O que é?
O padrão **Facade** fornece uma interface simplificada e unificada para um conjunto complexo de _classes, bibliotecas ou subsistemas._

#### Qual problema resolve?
Em sistemas com diversos módulos e responsabilidades, a complexidade da interação entre objetos pode dificultar a utilização correta e segura dos serviços oferecidos.

#### Como ele resolve?
Cria uma classe que centraliza e simplifica a comunicação com os módulos internos, oferecendo métodos de alto nível, escondendo a complexidade interna.

#### Exemplos de uso
- Sistema de geração de relatórios: coleta de dados, formatação de layout, exportação em PDF ou Excel, envio por e-mail
- Sistema de autenticação: validação de campos, consulta ao banco, verificação de senha com hash, geração de token
- Operações bancárias: validação de saldo, checagem de limite, geração de comprovante, registro no histórico, notificação do usuário

#### Exemplo implementado
Um **motor de jogo** simplificado, onde o `GameEngineFacade` coordena múltiplos sistemas internos (cenário, jogador, som e interface), expondo um único método para inicializar o jogo de forma prática e controlada.


---


## 🤖 Behavioral Patterns

Esses padrões estão relacionados a **algoritmos** e à **atribuição de responsabilidades entre objetos**.

### 📨 Observer

#### O que é?
O padrão **Observer** define uma dependência de **um-para-muitos** entre objetos, onde mudanças em um objeto (Subject) são automaticamente notificadas a todos os objetos interessados (Observers).

#### Qual problema resolve?
Permite manter objetos sincronizados com mudanças em outro objeto, promovendo baixo acoplamento entre os componentes do sistema.

#### Como ele resolve?
Define um "sujeito" que mantém uma lista de "observadores". Quando o estado do sujeito muda, ele notifica todos os observadores registrados, que podem reagir conforme necessário.

#### Exemplos de uso
- Sistemas de notificação: e-mail, SMS, push
- Atualização de interfaces gráficas com base em mudanças de dados
- Monitoração de sensores em tempo real: temperatura, pressão etc.
- Plataformas de e-commerce com atualização automática de status de pedidos

#### Exemplo implementado
Simulação de um sistema de pedidos (`Order`) com múltiplos observadores:  
`CustomerNotifier`, `LogisticsService` e `InvoiceService` reagem automaticamente às mudanças de status de um pedido.


---


### 🧠 Strategy

#### O que é?
O padrão **Strategy** permite definir uma família de algoritmos, encapsulá-los e torná-los intercambiáveis em tempo de execução.

#### Qual problema resolve?
Permite que um objeto altere seu comportamento **sem modificar sua estrutura interna**, trocando dinamicamente a estratégia utilizada para realizar uma tarefa.

#### Como ele resolve?
Define uma interface comum para as estratégias e permite que o objeto cliente alterne entre diferentes implementações em tempo de execução, de forma flexível e desacoplada.

#### Exemplos de uso
- Algoritmos de ordenação: bubble sort, quick sort, etc
- Regras de cálculo de frete ou desconto
- Processamento de pagamento com múltiplas formas: cartão, boleto, pix
- Cálculo de imposto: ICMS, IPI, ISS, IRPF, etc

#### Exemplo implementado
Um robô que pode alternar dinamicamente entre três comportamentos:  
`NormalBehavior`, `DefensiveBehavior` e `AggressiveBehavior`.  
A estratégia ativa pode ser alterada em tempo de execução com base no contexto da aplicação.

A implementação define uma estratégia padrão (`NoBehavior`) para evitar `NullPointerException` caso o método `move()` seja chamado sem que uma estratégia tenha sido explicitamente definida.

---


### 📝 Command

#### O que é?
O padrão **Command** encapsula uma solicitação como um objeto, permitindo executá-la, armazená-la e desfazê-la de forma independente.

#### Qual problema resolve?
Desacopla o objeto que emite uma solicitação daquele que a executa, permitindo flexibilidade, histórico de ações e capacidade de desfazer/refazer operações.

#### Como ele resolve?
Cada comando implementa uma interface comum com os métodos `execute()` e `undo()`. Os comandos são executados por um emissor (invoker) e podem ser armazenados em uma pilha para controle de histórico.

#### Exemplos de uso
- Editores de texto com funcionalidade de desfazer/refazer
- Botões de UI mapeados para operações: Ctrl+C, Ctrl+V, Ctrl+Z
- Sistemas de transações que precisam de capacidade de rollback
- Sistemas de processamento em lote com comandos em fila
- Engines de jogos com ações reversíveis de jogador

#### Exemplo implementado
Simulação de um **editor de texto**, com suporte a comandos como `Copiar`, `Cortar`, `Colar` e `Desfazer`.  
A aplicação mantém um histórico de comandos e permite desfazer operações.
