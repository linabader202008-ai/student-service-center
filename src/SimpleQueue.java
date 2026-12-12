public class SimpleQueue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) {
            this.data = data;
            next = null;
        }
    }
    private Node<T> front;
    private Node<T> rear;
    private int size;

    public SimpleQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        size++;
    }

    public void enqueueFromFront(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            newNode.next = front;
            front = newNode;
        }
        size++;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public T dequeue() {
        if (isEmpty()) {
            System.out.print("Queue is Empty ");
            return null;
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T dequeueFromEnd() {
        if (isEmpty()) {
            System.out.print("Queue is Empty ");
            return null;
        }
        if (front == rear) {
            return dequeue();
        }
        Node<T> current = front;
        while (current.next.next != null) {
            current = current.next;
        }
        T data = rear.data;
        rear = current;
        current.next = null;
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.print("Is Empty ");
            return null;
        }
        return front.data;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.print("Queue is Empty ");
        }
        Node<T> current = front;
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}
