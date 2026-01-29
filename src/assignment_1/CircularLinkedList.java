package assignment_1;

public class CircularLinkedList {
    Node head;

    static class Node {
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }

    // Q13 – Insert
    public Node insert(int data){
        Node newNode = new Node(data);
        if(head == null){
            newNode.next = newNode;
            head = newNode;
            return head;
        }

        Node temp = head;
        while(temp.next != head){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;
        return head;
    }

    // Q15 – Search
    public boolean search(int key){
        if(head == null) return false;

        Node temp = head;
        do{
            if(temp.data == key) return true;
            temp = temp.next;
        } while(temp != head);
        return false;
    }
}