package assignment_1;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //  Array Operations
        System.out.println("=== Array Operations (Odd Questions) ===");

        int[] arr = {1,2,3,4,5};

        // Q1 – Clone Array
        int[] cloned = ArrayOperations.cloneArray(arr);
        System.out.println("Q1 – Cloned Array: " + Arrays.toString(cloned));

        // Q3 – Remove Specific Element
        int[] removedValue = ArrayOperations.removeElement(arr, 3);
        System.out.println("Q3 – After Removing 3: " + Arrays.toString(removedValue));

        //  Singly Linked List
        System.out.println("\n=== Singly Linked List (Odd Questions) ===");

        SinglyLinkedList singly = new SinglyLinkedList();
        SinglyLinkedList.Node n1 = new SinglyLinkedList.Node(10);
        SinglyLinkedList.Node n2 = new SinglyLinkedList.Node(20);
        SinglyLinkedList.Node n3 = new SinglyLinkedList.Node(30);

        singly.head = n1;
        n1.next = n2;
        n2.next = n3;

        // Q5 – Concatenate
        SinglyLinkedList.Node n4 = new SinglyLinkedList.Node(40);
        singly.concatenate(n4);
        System.out.println("Q5 – After Concatenation, Search 40: " + singly.search(40));

        // Q7 – Search
        System.out.println("Q7 – Search 20: " + singly.search(20));

        // Q9 – Delete at Position
        singly.deleteAtPosition(1);
        System.out.println("Q9 – After Deletion at pos 1, Search 20: " + singly.search(20));

        // 3) Doubly Linked List
        System.out.println("\n=== Doubly Linked List (Odd Questions) ===");

        DoublyLinkedList doubly = new DoublyLinkedList();
        DoublyLinkedList.Node d1 = new DoublyLinkedList.Node(5);
        DoublyLinkedList.Node d2 = new DoublyLinkedList.Node(10);
        DoublyLinkedList.Node d3 = new DoublyLinkedList.Node(5);

        doubly.head = d1;
        d1.next = d2;
        d2.prev = d1;
        d2.next = d3;
        d3.prev = d2;

        // Q11 – Reverse Print
        System.out.print("Q11 – Reverse Print: ");
        doubly.reversePrint();


        // 4) Circular Linked List
        System.out.println("\n=== Circular Linked List (Odd Questions) ===");

        CircularLinkedList circular = new CircularLinkedList();
        circular.insert(1);
        circular.insert(2);
        circular.insert(3);

        // Q13 – Insert already done
        // Q15 – Search
        System.out.println("Q15 – Search 2: " + circular.search(2));
    }
}