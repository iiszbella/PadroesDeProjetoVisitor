Atividade da disciplina de Padrões de Projeto – Visitor

O projeto desenvolvido aplica o padrão Visitor em um cenário de e-commerce, simulando operações sobre diferentes elementos do sistema, como produtos, clientes e pedidos.
A ideia central é demonstrar como o Visitor permite adicionar novas funcionalidades sem modificar as classes existentes, separando a lógica das operações da estrutura dos objetos.

No modelo proposto, a interface Visitor define os métodos de visita para cada tipo de elemento, enquanto a classe EcommerceVisitor implementa essas operações concretas, como exibir informações, calcular totais ou gerar relatórios.
As classes Produto, Cliente e Pedido representam os elementos visitáveis e implementam a interface Ecommerce, que contém o método aceitar(visitor). Esse método permite que o visitante execute ações específicas sobre cada tipo de objeto.

Escolhi o cenário de e-commerce porque ele ilustra bem a lógica do Visitor: o sistema precisa realizar diferentes operações sobre objetos distintos sem alterar suas classes.
O uso do Visitor torna o código mais flexível, facilita a adição de novas funcionalidades e mantém o princípio de baixo acoplamento entre as partes do sistema.


Diagrama UML - https://drive.google.com/file/d/1ZzKR_PgCbeyzfFXKXcTp-pFrewtQs0JJ/view?usp=sharing
