
public class Main {
    static class LinkedList {
        Node head;
        LinkedList() {}

        LinkedList(Node head) {
            this.head = head;
        }
    }
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static void print(LinkedList list) {
        Node current = list.head;
        while(current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static LinkedList merge(LinkedList list1, LinkedList list2) {
        Node n1 = list1.head;
        Node n2 = list2.head;

        Node dummyHead = new Node(0);
        Node current = dummyHead;
        while(n1 != null && n2 != null) {
            if(n1.data < n2.data) {
                current.next = n1;
                n1 = n1.next;
            } else {
                current.next = n2;
                n2 = n2.next;
            }
            current = current.next;
        }
        if(n1 != null) {
            current.next = n1;
        } else {
            current.next = n2;
        }

        return new LinkedList(dummyHead.next);
    }

    public static LinkedList reverse(LinkedList list) {
        Node prev = null;
        Node current = list.head;
        while(current != null) {
            Node nextNode = current.next; //stores next node
            current.next = prev; // Reverse the link
            prev = current; // Move prev to current
            current = nextNode; // Move to next node
        }
        return new LinkedList(prev);
    }

    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        list1.head = new Node(1);
        list1.head.next = new Node(3);
        list1.head.next.next = new Node(5);

        print(list1);

        LinkedList list2 = new LinkedList();
        list2.head = new Node(2);
        list2.head.next = new Node(4);
        list2.head.next.next = new Node(6);

        print(list2);

        LinkedList mergedList = merge(list1, list2);
        print(mergedList);

        LinkedList reversedList = reverse(mergedList);
        print(reversedList);
    }
}
