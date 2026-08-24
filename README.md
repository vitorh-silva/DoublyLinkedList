# Lista Duplamente Encadeada

**Aluno:** Vitor Hugo da Silva

## Sobre o Projeto
Se trata de uma lista duplamente encadeada na linguagem Java, onde cada nó é estruturalmente conectado para ambos os sentidos (next e previous).

## Implementação
A estrutura foi construída utilizando exclusivamente objetos da classe `Node`. Cada nó armazena um valor inteiro e mantém ligações duplas, ou seja, possui referências consistentes tanto para o nó seguinte (`next`) quanto para o nó anterior (`previous`). 

A classe principal, `DoublyLinkedList`, gerencia essas conexões e mantém referências diretas para o primeiro nó (`begin`) e para o último nó (`end`) da lista. A lógica de inserção e remoção foi cuidadosamente estruturada para tratar casos de listas vazias, remoções nas extremidades e no meio da estrutura, garantindo que nenhum ponteiro se perca e que o encadeamento duplo permaneça íntegro após qualquer operação.

## Exemplo de Utilização

```java
public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        // Inserção de elementos
        list.insertValue(6);
        list.insertValue(3);
        list.insertValue(1);
        
        // Impressão inicial (Saída esperada: 6 <~> 3 <~> 1)
        System.out.println("Lista após inserções:");
        list.printList();

        // Remoção de um elemento (ex: valor 3 no meio da lista)
        list.deleteValue(3);
        
        // Impressão final (Saída esperada: 6 <~> 1)
        System.out.println("Lista após remoção do valor 3:");
        list.printList();
    }
}
