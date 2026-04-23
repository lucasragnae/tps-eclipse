package stackModule;

public class SimpleLinkedStack<E> implements SimpleStack<E> {

    // Definicion de nodo
    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        public Node(E data) {
            this.data = data;
            this.prev = null;
        }
    }

    // Definicion del stack
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public SimpleLinkedStack() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public void push(E element) {
        Node<E> newNode = new Node<>(element);

        // caso stack vacío
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else { // agregar al final
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    @Override
    public E pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        E removedData = tail.data;

        if (size == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
        }

        size--;
        return removedData;
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return tail.data;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

}
