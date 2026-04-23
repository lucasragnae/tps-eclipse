package queueModule;

public class SimpleArrayQueue<E> implements SimpleQueue<E> {
    private static final int DEFAULT_CAPACITY = 4;
    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public SimpleArrayQueue() {
        elements = (E[]) new Object[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public SimpleArrayQueue(int capacity) {
        elements = (E[]) new Object[capacity];
    }

    @Override
    public void enqueue(E element) {
        checkCapacity();
        elements[size] = element;
        size++;
    }

    @Override
    public E dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        E element = elements[0];
        shiftLeft(0);

        return element;
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return elements[0];
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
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

    // -------- Metodos Auxiliares ----------
    private void validateIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
    }

    // si se lleno de elementos aumenta la capacidad el doble
    @SuppressWarnings("unchecked")
    private void checkCapacity() {
        if (size == elements.length) {
            E[] newArray = (E[]) new Object[elements.length * 2];

            for (int i = 0; i < elements.length; i++) {
                newArray[i] = elements[i];
            }

            elements = newArray;
        }
    }

    // correr hacia la izquierda
    private void shiftLeft(int index) {
        for (int j = index; j < size - 1; j++) {
            elements[j] = elements[j + 1];
        }
        elements[size - 1] = null;
        size--;
    }

}