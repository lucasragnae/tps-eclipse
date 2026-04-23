package listModule;
import java.util.Scanner;

public class SimpleArrayList<E> implements SimpleList<E> {
	
	private int size=0;
	private E[] elements;
	private static final int DEFAULT_SIZE=4;//final es constante
	private Scanner scanner;

	
	/*cuando el código se compila y pasa a tiempo de ejecución, 
	 * la Máquina Virtual de Java (JVM) "borra" esa <E> y la
	 *  reemplaza por la clase más genérica posible: Object. 
	 *  Java hace esto para mantener la compatibilidad con 
	 *  versiones viejísimas del lenguaje (*/
	
	@SuppressWarnings("unchecked")
	public SimpleArrayList() {
		// casteo array de object a E
		elements=(E[]) new Object[DEFAULT_SIZE];
	}
	
	@SuppressWarnings("unchecked")
	public SimpleArrayList(int capacity) {
		elements=(E[]) new Object[capacity];
	}

	@Override
	public boolean add(E element) {
		// TODO Auto-generated method stub
		if(!thereIsSpace())
		{

			elements=crearDuplicadoExpandido();
		}

		//agregar
		elements[size]=element;
		size++;

		
		return true;
	}

	@Override
	public void add(int index, E element) {
		// TODO Auto-generated method stub
		
		if(!thereIsSpace())
		{

			elements=crearDuplicadoExpandido();
		}

		//agregar y mover todos
		validateIndex(index);
		System.arraycopy(elements, index, elements, index+1, size()-index);;
		elements[index]=element;
		size++;


	}

	@Override
	public E remove(int index) {
		// TODO Auto-generated method stub

		validateIndex(index);
		E elementoBorrado=elements[index];
		System.arraycopy(elements, index+1, elements, index, size()-index-1);;
		//[1,2,3,4] borrar index 1 =2
		//de [1,2,3,4] - copiamos desde index=2 - [3,4] - y pegamos en el mismo array - desde el indice 1 [2]
		//queda [1,3,4,4]
		size--;//achicamos size
		elements[size]=null; //borramos el duplicado

		return elementoBorrado;
	}

	@Override
	public boolean remove(Object object) {
		// TODO Auto-generated method stub
		int indexResult=getIndex(object);
		
		if(indexResult!=-1)
		{
			remove(indexResult);
			return true;
		}
		return false;
	}

	@Override
	public void clear() { 
		// TODO Auto-generated method stub
		for (int i = 0; i < size; i++) {
			elements[i]=null;
		}
		size=0;
		
	}
	
	public int getIndex(Object object) {
		// TODO Auto-generated method stub
		for (int i = 0; i < size; i++) {
			if(elements[i].equals(object))
			{
				return i;
			}
		}
		return -1;
	}

	@Override
	public boolean contains(Object object) {
		// TODO Auto-generated method stub
		for (int i = 0; i < size; i++) {
			if(elements[i].equals(object))
			{
				return true;
			}
		}
		return false;
	}

	@Override
	public E get(int index) {
		// TODO Auto-generated method stub
		validateIndex(index);
		return elements[index];
	}
	

	public void validateIndex(int index) {
		// TODO Auto-generated method stub
		if(index<0 || index>=size) {throw new IndexOutOfBoundsException("Index was less to 0 or equals/greater than "+size);}
	}

	@Override
	public E set(int index, E element) {
		// TODO Auto-generated method stub
		E current=get(index);
		elements[index]=element;
		return current; //envia el viejo para dejar registro historico
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}
	
	public boolean thereIsSpace()
	{
		return !(size==elements.length);
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return size==0;
	}
	
	@SuppressWarnings("unchecked")
	public E[] crearDuplicadoExpandido()
	{
		 int size2=size*2;
		 E[] elements2=(E[]) new Object[size2];
		 System.arraycopy(elements, 0, elements2, 0, size);
		 return elements2;
	}

}
