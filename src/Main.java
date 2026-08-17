void main() {
    DoublyLinkedList list = new DoublyLinkedList();

    list.insertValue(6);
    list.insertValue(3);
    list.insertValue(6);
    list.insertValue(1);
    list.printList();
    System.out.println();
    System.out.println(list.getSize());
    System.out.println();

    list.deleteValue(8);
    list.printList();
    System.out.println();
    System.out.println(list.getSize());


    list.deleteValue(6);
    System.out.println();
    list.printList();
    System.out.println();
    System.out.println(list.getSize());

    list.deleteValue(3);
    System.out.println();
    list.printList();
    System.out.println();
    System.out.println(list.getSize());

    list.deleteValue(1);
    System.out.println();
    list.printList();
    System.out.println();
    System.out.println(list.getSize());

    list.deleteValue(6);
    System.out.println();
    list.printList();
    System.out.println();
    System.out.println(list.getSize());
}
