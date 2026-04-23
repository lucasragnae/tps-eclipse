package ListModule;

public class SimpleArrayList<E> implements SimpleList<E> {
    private static final int DEFAULT_CAPACITY = 4;
    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public SimpleArrayList() {
        elements = (E[]) new Object[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public SimpleArrayList(int capacity) {
        elements = (E[]) new Object[DEFAULT_CAPACITY];
    }

    @Override
    public boolean add(E element) {
        checkCapacity();
        elements[size] = element;
        size++;
        return true;
    }

    @Override
    public void add(int index, E element) {
        // comprobaciones
        validateIndex(index);
        checkCapacity();

        // correr elementos hacia la derecha
        for (int i = index; i < size; i++) {
            elements[i] = elements[i - 1];
        }

        elements[index] = element;
        size++;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }

    // Busca el elemento que le pases
    @Override
    public boolean conteins(Object object) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(object)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public E get(int index) {
        validateIndex(index);
        return elements[index];
    }

    @Override
    public E set(int index, E element) {
        E currentElement = get(index);
        elements[index] = element;
        return currentElement;
    }

    @Override
    public E remove(int index) {
        validateIndex(index);
        E objectRemoved = elements[index];
        shiftLeft(index);

        return objectRemoved;
    }

    @Override
    public boolean remove(Object object) {
        // buscar objeto
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(object)) {
                shiftLeft(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    // Metodos auxiliares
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