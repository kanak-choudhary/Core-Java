
// class Node {
//     int data;
//     Node prev;
//     Node next;
//     Node(int data) {
//         this.data = data;
//         this.prev = null;
//         this.next = null;
//     }
// }
// class DoublyLinkedList {
//     Node head;
//     // Insert node at the end
//     void insertAtEnd(int data) {
//         Node newNode = new Node(data);
//         if (head == null) {
//             head = newNode;
//             return;
//         }
//         Node temp = head;
//         while (temp.next != null) {
//             temp = temp.next;
//         }
//         temp.next = newNode;
//         newNode.prev = temp;
//     }
//     // Reverse Doubly Linked List
//     void reverse() {
//         Node current = head;
//         Node temp = null;
//         while (current != null) {
//             temp = current.prev;
//             current.prev = current.next;
//             current.next = temp;
//             current = current.prev;
//         }
//         // Update head
//         if (temp != null) {
//             head = temp.prev;
//         }
//     }
//     // Display list
//     void display() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + " ⇄ ");
//             temp = temp.next;
//         }
//         System.out.println("NULL");
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         DoublyLinkedList list = new DoublyLinkedList();
//         list.insertAtEnd(10);
//         list.insertAtEnd(20);
//         list.insertAtEnd(30);
//         list.insertAtEnd(40);
//         System.out.println("Original List:");
//         list.display();
//         list.reverse();
//         System.out.println("Reversed List:");
//         list.display();
//     }
// }
// 2. 
class Node {

    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DoublyLinkedList{

//  3.    
    Node head;

    void insertAtEnd(int data) {
        Node newNode = new Node(data); // 10
        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;  // 

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }


    // 5.

    void reverse() {
        Node current = head;
        Node temp = null;
        while (current != null) {

            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        if (temp != null) {
            head = temp.prev;
        }
    }
    // 4. 

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ⇄ ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}

class Main{

    public static void main(String[] args) {
// 1.
        DoublyLinkedList list = new DoublyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);

        System.out.println("Original List:");
        list.display();

        // 10 ⇄ 20 ⇄ 30 ⇄ 40 ⇄ NULL
        list.reverse();

        System.out.println("Reversed List:");
        list.display();
        


        

    }
}
