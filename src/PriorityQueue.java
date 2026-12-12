public class PriorityQueue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        int pri;
        Node(T data, int pri) {
            this.pri = pri;
            this.data = data;
            next = null;
        }
    }
    private int size;
    private Node<T> head;

    public PriorityQueue() {
        head = null;
        size = 0;
    }

    public void add(T data, int pri) {
        Node<T> newNode = new Node<>(data, pri);
        if (isEmpty() || head.pri > pri) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null && current.next.pri <= pri) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    // An undone request precedes other requests with the same priority.
    public void restore(T data, int pri) {
        Node<T> newNode = new Node<>(data, pri);
        if (isEmpty() || head.pri >= pri) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null && current.next.pri < pri) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    public T poll() {
        if (isEmpty()) {
            System.out.print("Priority is Empty ");
            return null;
        }
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }

    // Undo an insertion by matching the original request object.
    public T removeRequest(T obj) {
        if (isEmpty()) {
            System.out.print("Priority is Empty ");
            return null;
        }
        if (head.data == obj) {
            T data1 = head.data;
            head = head.next;
            size--;
            return data1;
        }
        Node<T> current = head;
        while (current.next != null) {
            if (current.next.data == obj) {
                T data2 = current.next.data;
                current.next = current.next.next;
                size--;
                return data2;
            }
            current = current.next;
        }
        return null;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.print("Priority is Empty ");
            return null;
        }
        return head.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
