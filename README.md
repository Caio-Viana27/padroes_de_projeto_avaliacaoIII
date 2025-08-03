# Padroes de Projeto (AvaliacaoIII)

### Documentação: Questão_I

### Padrão escolhido: State

### Razão:

Para solucionar o problema proposto na primeira questão, optamos por utilizar o State, pois ele permite que o comportamento de um objeto "Context", nesse caso "BoletimProva", seja modificado a partir de seu estado atual que é encapsulado por um objeto "State", onde tambem é passivel de mudanca de estado de acordo com determinadas regras estipuladas pelo objeto State.

A pricipal vantagem da utilizacao do state nesse caso, seria evitar a abordagem monolítica, na qual o objeto BoletimProva precisaria utilizar diversas estruturas condicionais para decidir o seu comportamento a depender do seu estado atual. Através da utilização do State, foi possível remover estas estruturas assim como seus comportamentos específicos do BoletimProva, movendo os comportamentos para um objeto "ConcreteState" devido.

### Participantes:

- > State(FaseProva)
- > ConcreteState(PreProva, MomentoLargada, Pista, PosProva)
- > Context(BoletimProva)

### Modificações (Extra):

Optamos por criar duas interfaces Boletim e FaseBoletim, para que fosse possível manter um maior encapsulamento na classe BoletimProva, uma vez que alguns objetos "State" necessitariam de métodos específicos para realizar modificações em dados na classe BoletimProva e caso adicionassemos tais metodos em BoletimProva, ambas as classes Cliente e State teriam acesso a métodos dos quais não deveriam. Para solucionar decidimos, criar uma interface genérica para ser utilizada pelo cliente e uma interface específica para ser utilizada pelos objetos State. Dessa forma tanto o state quanto o cliente somente teriam acesso aos métodos que eles podem e precisam usar, mantendo um maior controle sobre os dados da classe BoletimProva.

### Documentação: Questão_II

### Padrão escolhido: Chain of Responsibility

### Razão:

Para solucionar o problema proposto na segunda questão, optamos por utilizar o Chain of Responsibility, uma vez que, a partir de sua utilização seríamos capazes de configurar os objetos "Apurador" de forma livre adicionando ou removendo regras conforme fosse necessário.

Contudo, para resolver o problema, não bastava garantir que o apurador fosse configurável, mas também que os objetos "RegraApuração" fossem capazes de decidir de forma individual, se eles eram aplicáveis ou não a partir dos dados do boletim recebido, nesse contexto o Chain of responsibility também se encaixa perfeitamente a medida que sua aplicação não é garantida, ou seja, está condicionada a sua aplicabilidade a depender da requisição recebida, nesse caso os dados do BoletimProva.

### Participantes:

- > Handler(RegraApuracao)
- > ConcreteHandler(RegraTempoDeProva, RegraTempoMaximoDeProva, RegraOrdemDosPrismas, RegraRegistrarTodosPrismas, RegraPenalizacaAtraso)
- > Client(Apurador)

### Modificações (Extra):

As modificações extras foram feitas pois acreditamos que seria o correto, caso este fosse um projeto real, mas entendemos que os problemas centrais por trás da primeira e segunda questões são solucionados primariamente pelos padrões State e Chain of Responsibility.

Após o planejamento das modificações e do padrão que utilizaríamos na segunda questão, percebemos que a aplicabilidade de uma mesma "RegraApuracao" poderia mudar a depender das características da prova e que para determinadas provas, por exemplo, seria necessário que a "RegraPenalizacaAtraso" tivesse sua aplicabilidade midificada.

Portanto, se a validação da aplicabilidade estivesse estaticamente ligada a "RegraPenalizacaAtraso" seria então, necessária a criação de uma subclasse, apenas para permitir a mudança de sua aplicabilidade. Logo, percebemos que uma quantidade muito grande de classes seriam criadas por conta desta característica.

Como solução, decidimos desacoplar a "aplicabilidade" das classes de "RegraApuracao", para que fosse permitida a variação de ambas, sem a necessidade de criação de subclasses, tiramos essa ideia do "Bridge", contudo não acreditamos que seja um "Brigde".

Uma segunda modificação extra foi pensada e aplicada a segunda questão, percebemos que o método "apurar" da classe "RegraApuração", tinham uma estrutura similar em todas as subclasses de "RegraApuracao". Logo, optamos por realizar uma fatoração e reprojetar o método "apurar", para ser um "Template Method", também criamos um método abstrato "AplicarRegra", o qual as subclasses de "RegraApuração" são forçados a implementar.

Dessa forma, evitamos a replicação de uma estrutura similar em todas as subclasses de "RegraApuração".

