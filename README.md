# 📚 Sistema de Biblioteca Digital em Java

Projeto desenvolvido em Java com o objetivo de praticar os fundamentos da **Programação Orientada a Objetos (POO)** e manipulação de listas dinâmicas no console.

## 🚀 Funcionalidades
- Cadastro de **Livros Físicos** (com controle de número de páginas)
- Cadastro de **E-books** (com controle de tamanho em MB)
- Listagem completa do catálogo formatada no console
- Sistema de **Empréstimo e Devolução** com validação de disponibilidade

## 🧠 Conceitos de POO Aplicados
- **Abstração e Encapsulamento:** Atributos protegidos (`private`) com acesso controlado via Getters e métodos específicos.
- **Herança (`extends`):** Reaproveitamento da estrutura base da classe mãe `Livro` nas classes filhas `LivroFisico` e `Ebook`.
- **Polimorfismo (`@Override`):** Comportamentos distintos para o método de empréstimo (livros físicos ficam indisponíveis ao serem emprestados, enquanto e-books liberam download ilimitado) e na exibição detalhada de cada obra.
- **Estruturas Dinâmicas:** Uso de `ArrayList<Livro>` para armazenar objetos de diferentes subclasses na mesma coleção.

## 🛠️ Tecnologias Utilizadas
- Java (JDK)
- Eclipse IDE
- Git & GitHub
