package dev.perfectbogus.abstraction;

public class Loop {

    static class Node {
        int value;
        Node next;

        Node(int x) {
            this.value = x;
            this.next = null;
        }
    }

    static boolean isLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (slow != null && fast != null && fast.next != null) {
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
            System.out.println("Loop detected");
        } else {
            System.out.println("Loop Not Detected");
        }

        Node headNull = null;
        if (isLoop(headNull)) {
            System.out.println("loop detected");
        } else {
            System.out.println("Loop not detected");
        }


        Node n = new Node(1);
        n.next = new Node(8);
        n.next.next = new Node(3);
        n.next.next.next = new Node(4);

        if (isLoop(n)) {
            System.out.println("loop detected");
        } else {
            System.out.println("Loop not detected");
        }
    }
}
