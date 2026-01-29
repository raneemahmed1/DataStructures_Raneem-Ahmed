package assignment_1;

public class SinglyLinkedList {
    Node head;

    static class Node {
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }

    // Q5 – Concatenate Two Lists
    public Node concatenate(Node head2){
        if(head == null) return head2;
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = head2;
        return head;
    }

    // Q7 – Search
    public int search(int key){
        Node temp = head;
        int pos = 0;
        while(temp != null){
            if(temp.data == key) return pos;
            temp = temp.next;
            pos++;
        }
        return -1;
    }

    // Q9 – Delete at Position
    public Node deleteAtPosition(int pos){
        if(head == null) return null;
        if(pos == 0) return head.next;

        Node temp = head;
        for(int i=0; i<pos-1; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
}