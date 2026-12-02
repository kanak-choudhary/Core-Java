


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

    class DoublyLinkedList {

        Node head;

        void insertAtBeginning(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        void insertAtEnd(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }

        void insertAtPosition(int data, int pos) {
            if (pos < 0) {
            

                System.out.println("Invalid position");
                    return;
            }
            if (pos == 0) {
                insertAtBeginning(data);
                return;
            }
            Node newNode = new Node(data);
            Node temp = head;
            for (int i = 0; i < pos - 1 && temp != null; i++) {
                temp = temp.next;
            }
            if (temp == null) {
                System.out.println("Invalid position");
                return;
            }
            newNode.next = temp.next;
            newNode.prev = temp;
            if (temp.next != null) {
                temp.next.prev = newNode;
            }
            temp.next = newNode;
        }

        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ⇄ ");
                temp = temp.next;
            }
            System.out.println("NULL");
        }
    }

    public class linkdlist{

        public static void main(String[] args) {
            DoublyLinkedList list = new DoublyLinkedList();
            list.insertAtEnd(10);
            list.insertAtEnd(20);
            list.insertAtEnd(30);
            list.insertAtEnd(40);
            System.out.println("Before Insertion:");
            list.display();
            list.insertAtPosition(25, 2);
            System.out.println("After Insertion:");
            list.display();
        }
    }

