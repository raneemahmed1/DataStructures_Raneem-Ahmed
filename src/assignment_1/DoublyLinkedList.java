package assignment_1;

public class DoublyLinkedList {
    Node head;

    static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data){
            this.data = data;
        }
    }

    // Q11 – Traverse in Reverse
    public void reversePrint(){
        Node temp = head;
        if(temp == null) return;

        // الوصول للذيول
        while(temp.next != null){
            temp = temp.next;
        }

        // الطباعة بالعكس
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
}