package task2;

public class CircularBuffer {
    private static class Node {
        String message;
        Node next;
    }
    private Node head;
    private Node tail;
    public CircularBuffer(int size) {
        Node first = new Node();
        Node current = first;

        for (int i = 0; i < size; i++) {
            current.next = new Node();
            current = current.next;
        }

        current.next = first;
        head = first;
        tail = first;
    }

    public synchronized void put(String message) throws InterruptedException {
        while (tail.next == head) {
            wait();
        }
        tail.message = message;
        tail = tail.next;
        notifyAll();
    }

    public synchronized String get() throws InterruptedException {
        while (head == tail) {
            wait();
        }
        String message = head.message;
        head.message = null;
        head = head.next;
        notifyAll();
        return message;
    }
}