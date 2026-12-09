package dev.perfectbogus.datastructures;

import java.awt.*;

public class LoopProblem {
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

        while (slow != null && fast.next.next != null) {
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
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head.next;

        if (isLoop(head)) {
            System.out.println("Loop detected");
        } else {
            System.out.println("Loop Not Detected");
        }


        Node headN = new Node(1);
        headN.next = new Node(2);
        headN.next.next = new Node(3);
        headN.next.next.next = new Node(4);

        if (isLoop(headN)) {
            System.out.println("Loop detected");
        } else {
            System.out.println("Loop not detected");
        }

        Node headNull = null;
        if (isLoop(headNull)) {
            System.out.println("Loop detected");
        } else {
            System.out.println("Loop not detected");
        }
    }
}
