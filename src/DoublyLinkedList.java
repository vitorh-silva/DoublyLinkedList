public class DoublyLinkedList {
    Node begin;
    Node end;

    public DoublyLinkedList(){
        this.begin = null;
        this.end = null;
    }

    public void insertValue(int value){
        Node newNode = new Node(value);
        if(begin == null && end == null){
            begin = newNode;
            end = begin;
        }

        else {
            end.next = newNode;
            newNode.previous = end;
            end = newNode;
        }
    }

    public boolean deleteValue(int value){
        Node currentNode = begin;
        Node previousNode = null;

        while (currentNode != null && currentNode.value != value){
             previousNode = currentNode;
             currentNode = currentNode. next;
        }

        if(currentNode == null){
            return false;
        }

        if(begin == end){
            begin = null;
            end = null;
            return true;
        }

        if (currentNode == begin){
            begin = currentNode.next;
            begin.previous = null;
            return true;
        }

        if (currentNode == end){
            end = previousNode;
            end.next = null;
            return true;
        }

        previousNode.next = currentNode.next;
        currentNode.next.previous = previousNode;
        return true;
    }

    public void printList(){
        Node currentNode = begin;

            while (currentNode != null) {
                    System.out.print(currentNode.value + " <~> ");
                    currentNode = currentNode.next;
            }

        System.out.print("null");
    }

    public int getSize(){
        Node currentNode = begin;
        int contador = 0;

        while(currentNode != null){
            currentNode = currentNode.next;
            contador++;
        }
        System.out.print("Size: ");
        return contador;
    }
}
