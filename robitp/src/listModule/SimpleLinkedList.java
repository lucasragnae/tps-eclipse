package listModule;

public class SimpleLinkedList<E> implements SimpleList<E> {
	

	
	public static class LinkedNode<E>{
		E data;
		private LinkedNode<E> next;
		private LinkedNode<E> prev;
		
		public LinkedNode(E data)
		{
			this.data=data;
			this.prev=null;
			this.next=null;
		}
		
	}
	
	private LinkedNode<E> head;
	private LinkedNode<E> tail;
	private int size;
	

	public SimpleLinkedList() {
		// TODO Auto-generated constructor stub
		this.head=null;
		this.tail=null;
		this.size=0;
		
	}

	@Override
	public boolean add(E element) {
		// TODO Auto-generated method stub
		LinkedNode<E> actual = new LinkedNode<E>(element);
		
		if(head==null)
		{
			tail=actual;
			head=actual;
		}
		else {
			actual.prev=tail; //al agregar el anterior al nuevo va a ser la cola (el ultimo)
			//actual.next = null
			tail.next=actual; //el siguiente del ultimo es el nuevo (el inverso de la priemr linea)
			//tail.prev = null (se mantiene el mismo anterior)
			tail=actual; //el ultimo ahora es actual
		}
		size++;		
		return true;
	}

	@Override
	public void add(int index, E element) {
		// TODO Auto-generated method stub
		validateIndex(index);
		LinkedNode<E> added=new LinkedNode<E>(element);
		LinkedNode<E> tempHead=head;
		
		if(index==0)
		{
			if(head==null)
			{
				tail=added;
			}
			else {
				head.prev=added;
			}
			
			head=added;
			size++;
			return;
		}
		
		if(index==size)
		{
			add(element);
			return;
		}
		
		for (int i = 0; i < index; i++) {

			tempHead=tempHead.next;
		}
		
		LinkedNode<E> prevTemp = tempHead.prev;
		
		prevTemp.next = added;
		added.prev=prevTemp;
		added.next=tempHead;
		tempHead.prev=added;
		size++;

	}
	
	public void validateIndex(int index) {
		// TODO Auto-generated method stub
		if(index<0 || index>=size) {throw new IndexOutOfBoundsException("Index was less to 0 or equals/greater than "+size);}
	}

	@Override
	public E remove(int index) {
		// TODO Auto-generated method stub
		
		validateIndex(index);
		LinkedNode<E> aBorrar=head;
		LinkedNode<E> continueBorrar;
		
		if(index==0)
		{
			continueBorrar=head.next;
			size--;
			
			if(size==0)
			{
				head=null;
				tail=null;
			}
			else {
				head=continueBorrar;
				continueBorrar.prev=null;
			}
			
			return aBorrar.data;
			
		}
		
		if(index==size)
		{
			aBorrar=tail;
			continueBorrar=tail.prev;
			tail=continueBorrar;
			tail.next=null;
			size--;
			return aBorrar.data;
			
		}
		
		for (int i = 0; i < index; i++) {

			aBorrar=aBorrar.next;
		}
		
		continueBorrar=aBorrar.prev;
		continueBorrar.next = aBorrar.next;
		continueBorrar=aBorrar.next;
		continueBorrar.prev = aBorrar.prev;
		size--;
		return aBorrar.data;

	}

	@Override
	public boolean remove(Object object) {
		// TODO Auto-generated method stub
		LinkedNode<E>loop=head;
		int flag=0;
		while (loop!=null) {
			if(loop==object)
			{
				remove(flag);
				return true;
			}
			else {
				loop=head.next;
				flag++;
			}
		}
		return false;
	}

	@Override
	public void clear() {
		// TODO Auto-generated method stub
		LinkedNode<E> loop=head;
		int flag=0;
		while (loop==null) {
			remove(flag);
			
		}

	}

	@Override
	public boolean contains(Object object) {
		// TODO Auto-generated method stub
		LinkedNode<E>temp=head;
		for (int i = 0; i < size; i++) {
			if(temp.equals(object))
			{
				return true;
			}
			else {
				temp=temp.next;
			}
		}
		return false;
	}

	@Override
	public E get(int index) {
		// TODO Auto-generated method stub
		validateIndex(index);
		LinkedNode<E> temp=head;
		for (int i = 0; i < size; i++) {
			if(index==i)
			{
				return temp.data;
			}
			else {
				temp=temp.next;
			}
		}
		return null;
	}

	@Override
	public E set(int index, E element) {
		// TODO Auto-generated method stub
		validateIndex(index);
		remove(index);
		add(index, element);
		return null;
	} 

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return head==null;
	}

}
