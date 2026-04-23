package stackModule;

public class SimpleArrayStack<E> implements SimpleStack<E> {
    private static final int DEFAULT_CAPACITY = 4;
    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public SimpleArrayStack() {
        elements = (E[]) new Object[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public SimpleArrayStack(int capacity) {
        elements = (E[]) new Object[capacity];
    }

    @Override
    public void push(E element) {
        checkCapacity();
        elements[size] = element;
        size++;
    }

    @Override
    public E pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        E element = elements[size];
        elements[size - 1] = null;
        size--;

        return element;
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return elements[size - 1];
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

}
