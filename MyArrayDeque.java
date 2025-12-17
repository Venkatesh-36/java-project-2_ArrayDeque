package Project;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

public class MyArrayDeque<T> implements Iterable<T>{
	
	Object[] arr = new Object[10];
	int size = 0;
	int head = 0;
	int tail = 0;
	
	//Adding..
	public boolean add(T element) {
		addLast(element);
		return true;
	}
	
	public void addFirst(T element) {
		if(element == null) {
			throw new NullPointerException("NO data.");   
		}
		head = (head-1+arr.length)%arr.length;
		arr[head] = element;
		size++;
		if(tail == head) {
			grow();
		}
	}
	
	public void addLast(T arr2) {
		if(arr2 == null) {
			throw new NullPointerException("No data."); 
		}
		arr[tail] = arr2;
		tail = (tail+1+arr.length)%arr.length;
		size++;
		if(head == tail) {
			grow();
		}
	}

	public boolean addAll(MyArrayDeque<T> element) {
		while(!element.isEmpty()) {
			addLast(element.poll());
		}
		return true;
	}
	
	//Offer..
	public boolean offer(T element) {
		return add(element);
	}
	
	public boolean offerFirst(T element) {
		addFirst(element);
		return true;
	}
	
	public boolean offerLast(T element) {
		addLast(element);
		return true;
	}
	
	//remove..
	public T remove() {
		return removeLast();
	}
	
	public T removeFirst() {
		if(size == 0) {
			throw new NoSuchElementException("Deque is empty");  
		}
		T first = (T) arr[head];
		arr[head] = null;
		head = (head+1)%arr.length;
		size--;
		return first;
	}
	
	public T removeLast() {
		if(size == 0) {
			throw new NoSuchElementException("Deque is empty");   
		}
		tail = (tail-1+arr.length)%arr.length;
		T last = (T) arr[tail];
		arr[tail] = null;
		size--;
		return last;
	}
	
	//remove the particular object...
	public boolean remove(Object obj) {
		return removeFirstOccurance(obj);
	}
	
	public boolean removeFirstOccurance(Object obj) {
		if(obj == null || size == 0) {
			return false;
		}
		int i= head;
		for(int count=0;count<size;count++) {
			if(arr[i] != null && arr[i].equals(obj)) {
			    int j =i;
			    while((j+1)%arr.length != tail) {
				    arr[j] = arr[(j+1)%arr.length];
				    j=(j+1)%arr.length;
			    }
			    arr[(tail-1+arr.length)%arr.length] = null;
			    tail = (tail-1+arr.length)%arr.length;
			    size--;
				return true;
			}
			i = (i+1)%arr.length;
		}
		return false;
	}
	
	public boolean removeLastOccurance(Object obj) {
		if(obj == null || size == 0) {
			return false;
		}
		int i= tail;
		for(int count=size;count>=0;count--) {
			if(arr[i] != null && arr[i].equals(obj)) {
				if(i==tail) {
					arr[tail] = null;
				    tail = (tail-1+arr.length)%arr.length;
				    size--;
					return true;
				}
			    int j =i;
			    while(j != tail) {
			    	int next = (j+1)%arr.length;
				    arr[j] = arr[next];
				    j=next;
			    }
			    arr[tail] = null;
			    size--;
				return true;
			}
			i = (i-1+arr.length)%arr.length;
		}
		return false;
	}
	
	public boolean removeAll(MyArrayDeque<T> element) {
		Object[] obj = element.toArray();
		for(int i=0;i<obj.length;i++) {
			if(obj[i] == null) {
				throw new NullPointerException("NO data.");   
			}
			removeFirstOccurance(obj[i]);
		}
		return true;	
	}
	
	public boolean retainAll(MyArrayDeque<T> element) {
		boolean found = false;
		int count = size;
		int next = head;
		for(int i=0;i<count;i++) {
			T element1 = (T) arr[next]; 
			next = (next+1)%arr.length;
			if(!element.contains(element1)) {
				removeFirstOccurance(element1);
				found = true;
				next = (next-1+arr.length)%arr.length;
			}
		}
		return found;
	}
	
	//poll..
	public T poll() {
		return pollFirst();
	}
	
	public T pollFirst() {
		if(size == 0) {
			return null;
		}
		return removeFirst();
	}
	
	public T pollLast() {
		if(size == 0) {
			return null;
		}
		return removeLast();
	}

	//peak...
	public T peek() {
		return peekFirst();
	}
	
	public T peekFirst() {
		if(size == 0) {
			return null;
		}
		return getFirst();
	}
	
	public T peekLast() {
		if(size == 0) {
			return null;
		}
		return getLast();	
	}
	
	//push and pop ..
	public void push(T element) {
		addFirst(element);
	}
	
	public T pop() {
		return removeLast();
	}
	
	//get..`
	public T getFirst() {
		if(size == 0) {
			throw new NoSuchElementException("Deque is empty");   
		}
		return (T) arr[head];
	}
	
	public T getLast() {
		if(size == 0) {
			throw new NoSuchElementException("Deque is empty");   
		}
		return (T) arr[(tail-1+arr.length)%arr.length];
	}
	
	//Array...
	public Object[] toArray() {
		Object[] result = new Object[size];
		for(int i=0;i<size;i++) {
			result[i] = arr[(head+i)%arr.length];
		}
		return result;
	}
	
	public <T> T[] toArray(T[] a) {
		int next = head;
		if(a.length<size) {
			a = (T[]) new Object[size];
		}
		for(int i=0;i<size;i++) {
			a[i] = (T) arr[next];
			next = (next+1)%arr.length;
		}
		if(a.length>size) {
			Arrays.fill(a, size, a.length, null);
		}
		return a;
	}
	
	//others..
	public T element() {
		return getFirst();
	}
	
	public int size() {
		return size;
	}
	
	public boolean isEmpty() {
		if(size == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void clear() {
		head = 0;
		tail = 0;
		size = 0;
		Arrays.fill(arr, null);
	}
	
	public MyArrayDeque<T> clone(){
		MyArrayDeque<T> copy = new MyArrayDeque<>();
		copy.size = this.size();
		copy.head = this.head;    //or zero
		copy.tail = this.tail;
		copy.arr = new Object[this.arr.length];
		System.arraycopy(this.arr, 0, copy.arr, 0, this.size);
		return copy;
	}
	
	public boolean contains(Object obj) {
		if(obj == null) {
			return false;
		}
		Object[] newObj = this.toArray();
		for(int i=0;i<newObj.length;i++) {
			if(newObj[i].equals(obj)) {
				return true;
			}
		}
		return false;
	}
	
	//Iterators...
	@Override
	public Iterator<T> iterator() {
		return new DequeIterator();
	}
	
	public Iterator<T> descendIterator(){
		return new DescendingDequeIterator();
	}
	
	//Not used..
	public void grow() {
		Object[] newArr = new Object[arr.length * 2];
		for(int i=0;i<size;i++) {
			newArr[i] = arr[(head+i)%arr.length];
		}
		head = 0;
		tail = size;
		arr = newArr;
	}
	
	public String toString() {
         String output = "[";
         for(int i=0;i<size;i++) {
        	 output = output+this.arr[(head+i)%arr.length]+"  ";
         }
         return output+"]";
	}
	
	public class DequeIterator implements Iterator<T>{
		
		int curser = head;
		int count = 0;
		int next = size;
		
		public boolean hasNext(){
			return count<next;
		}
		
		public T next() {
			if(!hasNext()) {
				throw new NoSuchElementException("No data.");
			}
			T e = (T) arr[curser];
			curser = (curser+1)%arr.length;
			count++;
			return e;
		}
		
	}
	
    public class DescendingDequeIterator implements Iterator<T>{
		
		int curser = (tail-1+arr.length)%arr.length;
		int next = size;
		int count = next;
		
		public boolean hasNext(){
			return count > 0;
		}
		
		public T next() {
			if(!hasNext()) {
				throw new NoSuchElementException("No data.");
			}
			T e = (T) arr[curser];
			curser = (curser-1+arr.length)%arr.length;
			count--;
			return e;
		}
		
	}

}
