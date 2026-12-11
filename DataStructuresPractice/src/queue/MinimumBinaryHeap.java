package queue;

import java.util.Arrays;

public class MinimumBinaryHeap <T extends Comparable<T>> implements PriorityQueue<T>{

	public final static int NO_PARENT = -1;
	public final static int NO_LEFT_CHILDREN = -1;
	public final static int NO_RIGTH_CHILDREN = -1;
	
	private T[] heap;
	private int size;
	private int capacity;
	
	public MinimumBinaryHeap(int capacity) {
		this.capacity = capacity;
		this.size = 0;
		this.heap = (T[]) new Comparable[capacity];
	}
	
	public int getParentIndex(int elementIndex) {
		
		checkMinusOne(elementIndex);
		checkBiggerSize(elementIndex);
		
		if (elementIndex == 0) {
			return NO_PARENT;
		} else {
			return (elementIndex-1) / 2;
		}
	}
	
	public int getLeftChildIndex(int elementIndex) {
		
		checkMinusOne(elementIndex);
		checkBiggerSize(elementIndex);
		
		int index = 2*elementIndex + 1;
		if (index < size) {
			return index;
		} else {
			return NO_LEFT_CHILDREN;
		}
	}
	
	public int getRightChildIndex(int elementIndex) {
		
		checkMinusOne(elementIndex);
		checkBiggerSize(elementIndex);
		
		int index = 2*elementIndex + 2;
		if (index < size) {
			return index;
		} else {
			return NO_RIGTH_CHILDREN;
		}
	}
	
	public boolean hasGreaterValueThan(int comparedIndex, int referenceIndex) {
		
		checkMinusOne(comparedIndex);
		checkBiggerSize(comparedIndex);
		checkMinusOne(referenceIndex);
		checkBiggerSize(referenceIndex);
		
		if (heap[comparedIndex].compareTo(heap[referenceIndex]) > 0) {
			return true;
		} else {
			return false;
		}
	}
	
	public int getChildIndexWithLowestValue(int elementIndex) {
		
		checkMinusOne(elementIndex);
		checkBiggerSize(elementIndex);
		
		int leftIndex = getLeftChildIndex(elementIndex);
		int rightIndex = getRightChildIndex(elementIndex);
		
		if (leftIndex == NO_LEFT_CHILDREN) {
			return rightIndex;
		} else if (rightIndex == NO_RIGTH_CHILDREN) {
			return leftIndex;
		} else {
			if (hasGreaterValueThan(leftIndex, rightIndex)) {
			    return rightIndex;
			} else {
			    return leftIndex;
			}
		}
	}
	
	@Override 
	public String toString() {
		return Arrays.toString(Arrays.copyOf(heap, size));
		}
	
	@Override
	public boolean isEmpty() {
		return (size == 0);
	}
	
	public void setHeap(T[] heap) {
	    this.heap = heap;
	    this.capacity = heap.length;
	    this.size = heap.length;
	}
	
	void swapElements(int index1, int index2) {
		checkBiggerSize(index1);
		checkBiggerSize(index2);
		checkMinusOne(index1);
		checkMinusOne(index2);
		T temporal = heap[index1];
		heap[index1] = heap[index2];
		heap[index2] = temporal;
	}
	
	private void filterUp(int elementIndex) {
		int parentIndex = getParentIndex(elementIndex);
		if (parentIndex != NO_PARENT) {
			if (hasGreaterValueThan(parentIndex, elementIndex)) {
				swapElements(elementIndex, parentIndex);
				filterUp(parentIndex);
			}
		}
	}
	
	private void filterDown(int elementIndex) {
	    int lowestChild = getChildIndexWithLowestValue(elementIndex);
	    if (lowestChild != NO_LEFT_CHILDREN) {
	        if (hasGreaterValueThan(elementIndex, lowestChild)) {
	            swapElements(elementIndex, lowestChild);
	            filterDown(lowestChild);
	        }
	    }
	}
	
	@Override
	public T extract() {
		if (size == 0) {
			throw new IllegalStateException();
		}
		
		T root = heap[0];
		
		size--;
		
		heap[0] = heap[size];

		if (size > 0) {
			filterDown(0);
		}
		
		return root;
	}
	
	@Override
	public void insert(T element) {
		if (element == null) {
			throw new NullPointerException();
		}
		if (size == capacity) {
			throw new IllegalStateException();
		}
		heap[size] = element;
		size++;
		filterUp(size-1);
	}
	
	
	private void checkMinusOne(int elementIndex) {
		if (elementIndex == -1) {
			throw new IllegalArgumentException();
		}
	}
	
	private void checkBiggerSize(int elementIndex) {
		if (elementIndex >= size) {
			throw new IllegalArgumentException();
		}
	}

	@Override
	public int getSize() {
		return size;
	}

	/*================== EJERCICIOS PARA EXAMEN ========================= */

	public int countElementsGreaterThan(T element){
		if (element == null) {
			throw new NullPointerException();
		}
		int counter = 0;
		for (int i = 0; i < size; i++){
			if (heap[i].compareTo(element) > 0){
				counter++;
			}
		}
		return counter;
	}

	public int countElementsSmallerThan(T element){
		if (element == null) {
			throw new NullPointerException();
		}
		int counter = 0;
		for (int i = 0; i < size; i++){
			if (heap[i].compareTo(element) < 0){
				counter++;
			}
		}
		return counter;
	}

	public int countElementsEqualTo(T element){
		if (element == null){
			throw new NullPointerException();
		}
		int counter = 0;
		for (int i = 0; i < size; i++){
			if (heap[i].compareTo(element) == 0){
				counter++;
			}
		}
		return counter;
	}

	public int getIndexOf(T element){
		if (element == null) {
			throw new NullPointerException();
		}
		for (int i = 0; i < size; i++){
			if (heap[i].compareTo(element) == 0){
				return i;
			}
		}
		return -1;
	}

	public int getCountOfLeaves(){
		int counter = 0;
		for (int i = 0; i < size; i++){
			if (getLeftChildIndex(i) == NO_LEFT_CHILDREN &&
			getRightChildIndex(i) == NO_RIGTH_CHILDREN){
				counter++;
			}
		}
		return counter;
	}

	public int countNodesWithOneChild(){
		int counter = 0;
		for (int i = 0; i < size; i++){
			if (checkOneChild(i)){
				counter++;
			}
		}
		return counter;
	}

	//La version previa era menos optima que esta porque sacaba el indice dentro del
	//metodo cuando en el otro se podria usar el indice directamente
	private boolean checkOneChild(int index){
		if (getLeftChildIndex(index) == NO_LEFT_CHILDREN &&
				getRightChildIndex(index) != NO_RIGTH_CHILDREN){
			return true;
		}
        return getLeftChildIndex(index) != NO_LEFT_CHILDREN &&
                getRightChildIndex(index) == NO_RIGTH_CHILDREN;
    }

	public int getHeight(){
		if (isEmpty()) return -1;
		return (int) (Math.log(size) / Math.log(2));
	}

	public int getNumberOfNodesAtLevel(int level){
		if (level < 0){
			throw new IllegalArgumentException();
		}
		if (isEmpty() || level > getHeight()){
			return 0;
		}
		int counter = 0;
		int start = (int) Math.pow(2, level) - 1;
		int end = (int) Math.pow(2, level + 1) - 2;
		for (int i = start; i <= end && i < size; i++){
			counter++;
		}
		return counter;
	}

	public int getNumberOfElementsGreaterThanAt(T element, int level){
        if (element == null){
			throw new NullPointerException();
		}
		if (level < 0){
			throw new IllegalArgumentException();
		}
		if (isEmpty() || level > getHeight()){
			return 0;
		}
		int counter = 0;
		int start = (int) (Math.pow(2, level) - 1);
		int end = (int) (Math.pow(2, level + 1) - 2);
		for (int i = start; i <= end; i++){
			if (heap[i].compareTo(element) > 0){
				counter++;
			}
		}
		return counter;
	}

	public int getNumberOfElementsSmallerThanAt(T element, int level){
		if (element == null){
			throw new NullPointerException();
		}
		if (level < 0){
			throw new IllegalArgumentException();
		}
		if (isEmpty() || level > getHeight()){
			return 0;
		}
		int counter = 0;
		int start = (int) (Math.pow(2, level) - 1);
		int end = (int) (Math.pow(2, level + 1) - 2);
		for (int i = start; i <= end; i++){
			if (heap[i].compareTo(element) < 0){
				counter++;
			}
		}
		return counter;
	}

	public int getIndexOfSmallestElementAtLevel(int level){
		if (level < 0){
			throw new IllegalArgumentException();
		}
		if (isEmpty() || level > getHeight()){
			return -1;
		}
		int start = (int) Math.pow(2, level) - 1;
		int end = (int) Math.pow(2, level+1) - 2;
		T min = heap[start];
		for (int i = start; i <= end; i++){
			if (heap[i].compareTo(min) < 0){
                min = heap[i];
			}
		}
		return getIndexOf(min);
	}

}
