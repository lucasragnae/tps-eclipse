package ListModule;

public class SimpleLinkedList<E> implements SimpleList<E> {

    // Definicion de nodo
    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        public Node(E data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // Definicion de la lista
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public SimpleLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public boolean add(E element) {
        Node<E> newNode = new Node<>(element);

        // caso lista vacía
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else { // agregar al final
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
        return true;
    }

    @Override
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        if (index == size) {
            add(element);
            return;
        }

        Node<E> current = getNode(index);
        Node<E> previous = current.prev;
        Node<E> newNode = new Node<>(element);

        newNode.prev = previous;
        newNode.next = current;

        if (previous != null) {
            previous.next = newNode;
        } else {
            head = newNode;
        }

        current.prev = newNode;
        size++;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public boolean conteins(Object object) {
        Node<E> current = head;

        while (current != null) {
            if (object == null ? current.data == null : object.equals(current.data)) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    @Override
    public E get(int index) {
        validateIndex(index);
        Node<E> current = getNode(index);

        return (E) current.data;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public E remove(int index) {
        validateIndex(index);

        Node<E> current = getNode(index);

        Node<E> previous = current.prev;
        Node<E> next = current.next;

        // conectar el nodo anterior con el siguiente
        if (previous != null) {
            previous.next = next;
        } else {
            head = next;
        }

        // conectar el nodo siguiente con el anterior
        if (next != null) {
            next.prev = previous;
        } else {
            tail = previous;
        }

        size--;
        return current.data;
    }

    @Override
    public boolean remove(Object object) {
        Node<E> current = head;

        for (int i = 0; i < size; i++) {
            if (object == null ? current.data == null : object.equals(current.data)) {
                remove(i);
                return true;
            }
            current = current.next;
        }

        return false;
    }

    @Override
    public E set(int index, E element) {
        validateIndex(index);
        Node<E> current = getNode(index);

        E previousData = current.data;
        current.data = element;

        return previousData;
    }

    @Override
    public int size() {
        return size;
    }

    // Metodos auxiliares
    private void validateIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
    }

    private Node<E> getNode(int index) {
        Node<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

}
