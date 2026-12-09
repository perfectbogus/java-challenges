package dev.perfectbogus.datastructures;

public class Loop {

    static boolean isLoop(Node head) {

        Node slow = head;
        Node fast = head;

        while (slow != null && fast != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(3);
        head.next.next = new Node(4);
        head.next.next.next = head.next;

        if (isLoop(head)) {
            System.out.println("Loop detected!!!");
        } else {
            System.out.println("Not detected!!!");
        }
    }
}

class Node {
    int data;
    Node next;

    Node(int x) {
        this.data = x;
        this.next = null;
    }
}
