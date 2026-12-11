package hashtables;

public class ClosedHashTable<T extends Comparable<T>> extends AbstractHashTable<T> implements HashTable<T>{

	HashNode<T>[] associativeArray;
	HashStrategy hashStrategy;
	int previousPrimeNumber;
	double maxLoadFactor;
	double minLoadFactor;
	
	final static String INDEX_SEPARATOR_STRING = ":";
	final static String NODE_SPACING_STRING = "   ";
	private static final double NO_MIN_LOAD_FACTOR = -1;
	private static final double NO_MAX_LOAD_FACTOR = 2;
	
	
	public ClosedHashTable(int capacityB, HashStrategy hashStrategy) {
		/*
		if (capacityB < 3) {
			throw new IllegalArgumentException();
		}
		
		if (!isPrimeNumber(capacityB)) {
			capacityB = getNextPrimeNumber(capacityB);
		}
		
		if (hashStrategy == null) {
			throw new NullPointerException();
		}
		
		this.capacityB = capacityB;
		this.associativeArray = (HashNode<T>[]) new HashNode[capacityB];

	    this.hashStrategy = hashStrategy;
	    
	    for (int i = 0; i < capacityB; i++) {
	    	associativeArray[i] = new HashNode<T>();
	    }
	    
	    previousPrimeNumber = getPreviousPrimeNumber(capacityB);*/
	    this(capacityB, hashStrategy, NO_MAX_LOAD_FACTOR, NO_MIN_LOAD_FACTOR);
	}
	
	public ClosedHashTable(int capacityB, HashStrategy hashStrategy, 
			double maxLoadFactor, double minLoadFactor) {
		if (hashStrategy == null){
			throw new NullPointerException();
		}

		this.hashStrategy = hashStrategy;
		this.maxLoadFactor = maxLoadFactor;
		this.minLoadFactor = minLoadFactor;
		
		initializeEmptyAssociativeArray(capacityB);
	}
	
	public ClosedHashTable(int capacityB, HashStrategy hashStrategy,
            double maxLoadFactor) {

		this(capacityB, hashStrategy, maxLoadFactor, NO_MIN_LOAD_FACTOR);
	}

	
	protected HashNode<T> findMatchingNode(T element) {

	    int code = element.hashCode();

	    for (int attempts = 0; attempts < capacityB; attempts++) {

	        int index = hashFunction(element, attempts);

	        HashNode<T> node = associativeArray[index];

	        if (node.getStatus() == Status.EMPTY) {
	            return null;
	        }

	        if (node.getElement().hashCode() == code) {
	            return node;
	        }
	    }

	    return null;
	}

	@Override
	public boolean search(T element) {
		HashNode<T> node = findMatchingNode(element);
		
		if (node == null) {
			return false;
		}
		if (node.getStatus() == Status.DELETED) {
			return false;
		} else {
			return true;
		}
	}

	@Override
	public boolean remove(T element) {
		if (getElementNumber() == 0) {
		    throw new IllegalStateException();
		}
		
		HashNode<T> node = findMatchingNode(element);
		
		if (node == null || node.getStatus() == Status.DELETED) {
			return false;
		}
		
		removeElementFromNode(node);
		inverseDynamicResize();
		return true;
	}
	
	protected void removeElementFromNode(HashNode<T> element) {
		if (getElementNumber() == 0) {
		    throw new IllegalStateException();
		}
		
		if (element.getStatus() == Status.DELETED) {
			throw new IllegalArgumentException();
		}
		
		element.setStatus(Status.DELETED);
		
		elementNumber--;
	}

	@Override
	protected int hashFunction(T element, int attempts) {

	    if (hashStrategy == HashStrategy.LINEAR_PROBING) {
	        return linearProbing(element.hashCode(), attempts);

	    } else if (hashStrategy == HashStrategy.QUADRATIC_PROBING) {
	        return quadraticProbing(element.hashCode(), attempts);

	    } else {
	        return doubleHashing(element.hashCode(), attempts);
	    }
	}
	
	protected int linearProbing(int hashCode, int attempts) {

	    validateAttempts(attempts);

	    long result = (long) hashCode + attempts;

	    return (int) Math.floorMod(result, (long) capacityB);
	}
	
	protected int quadraticProbing(int hashCode, int attempts) {

	    validateAttempts(attempts);

	    long result = (long) hashCode + (long) attempts * attempts;

	    return (int) Math.floorMod(result, (long) capacityB);
	} 	
	
	protected int doubleHashing(int hashCode, int attempts) {

	    validateAttempts(attempts);

	    long result = (long) hashCode
	            + (long) attempts * jumpFunctionH(hashCode);

	    return (int) Math.floorMod(result, (long) capacityB);
	}
	
	protected int jumpFunctionH(int hashCode) {
		int r = previousPrimeNumber;
		return (r - Math.floorMod(hashCode, r));
	}
	
	private void validateAttempts(int attempts) {
	    if (attempts < 0 || attempts > capacityB) {
	        throw new IllegalArgumentException();
	    }
	}
	
	@Override
	public String toString() {
		String result = "";

	    for (int i = 0; i < associativeArray.length; i++) {

	        result += i + INDEX_SEPARATOR_STRING
	                + associativeArray[i].toString();

	        if (i < associativeArray.length - 1) {
	            result += NODE_SPACING_STRING;
	        }
	    }

	    return result;
	}
	
	protected HashNode<T> findAvailableNodeFor(T element){
		int attemps = 0;
		int deletedIndex = -1;
		
		while (attemps < capacityB) {
			int index = hashFunction(element, attemps);
			HashNode<T> currentNode = associativeArray[index];
			
			if (currentNode.getStatus() == Status.DELETED) {
				if (deletedIndex == -1) {
					deletedIndex = index;
				}
			} else if (currentNode.getStatus() == Status.VALID) {
				if (currentNode.getElement().equals(element)) {
					return null;
				}
			} else if (currentNode.getStatus() == Status.EMPTY) {
				if (deletedIndex != -1) {
					return associativeArray[deletedIndex];
				}
				return currentNode;
			}
			attemps++;
		}
		
		if (deletedIndex != -1) {
			return associativeArray[deletedIndex];
		}
		return null;
	}
	
	protected void addElementToNode(HashNode<T> node, T element) {
		if (capacityB == elementNumber) {
			throw new IllegalStateException();
		}
		if (element == null) {
			throw new NullPointerException();
		}
		if (node.getStatus() == Status.VALID) {
			throw new IllegalArgumentException();
		}
		node.setStatus(Status.VALID);
		node.setElement(element);
		elementNumber++;
	}
	
	@Override
	public boolean add(T element) {
		if (capacityB == elementNumber) {
			throw new IllegalStateException();
		}
		HashNode<T> node = findAvailableNodeFor(element);
		if (node == null) {
			return false;
		}
		addElementToNode(node, element);
		dynamicResize();
		return true;
	}
	
	protected void initializeEmptyAssociativeArray(int newCapacityB) {
		if (newCapacityB < 3) {
			throw new IllegalArgumentException();
		}
		if (!isPrimeNumber(newCapacityB)) {
			newCapacityB = getNextPrimeNumber(newCapacityB);
		}
		previousPrimeNumber = getPreviousPrimeNumber(newCapacityB);
		associativeArray = new HashNode[newCapacityB];
		
		for (int i = 0; i < newCapacityB; i++) {
			associativeArray[i] = new HashNode<T>();
		}
		elementNumber = 0;
		capacityB = newCapacityB;
	}
	
	
	protected void updateCapacity(int newCapacity) {
		if (newCapacity < elementNumber) {
			throw new IllegalArgumentException();
		}
		HashNode<T>[] oldArray = associativeArray;
		
		initializeEmptyAssociativeArray(newCapacity);
		
		for (int i = 0; i < oldArray.length; i++) {
			
			if (oldArray[i].getStatus() == Status.VALID) {
				add(oldArray[i].getElement());
			}
		}
	}
	
	protected void dynamicResize() {
		if (getLoadFactor() <= maxLoadFactor) {
			return;
		}
		updateCapacity(getNextPrimeNumber(capacityB*2));
	}
	
	protected void inverseDynamicResize() {
		if (getLoadFactor() >= minLoadFactor) {
			return;
		}
		int newCapacity = capacityB/2;
		if (newCapacity <= 3) {
			newCapacity = 3;
		} else {
			newCapacity = getPreviousPrimeNumber(newCapacity);
		}
		
		updateCapacity(newCapacity);
	}

	// ====================== EJERCICIOS PARA EXAMEN ======================

	public int countValidElements(){
		int counter = 0;
		for (int i = 0; i < associativeArray.length; i++){
			if (associativeArray[i].getStatus() == Status.VALID){
				counter++;
			}
		}
		return counter;
	}

	public int getNumberOfElementsGreaterThan(T element){
		if (element == null){
			throw new NullPointerException();
		}
		int counter = 0;
		for (int i = 0; i < associativeArray.length; i++){
			if (associativeArray[i].getStatus() == Status.VALID) {
				if (associativeArray[i].getElement().compareTo(element) > 0) {
					counter++;
				}
			}
		}
		return counter;
	}

	public int getIndexOf(T element){
		if (element == null){
			throw new NullPointerException();
		}
		int index = -1;
		for (int i = 0; i < associativeArray.length; i++){
			if (associativeArray[i].getStatus() == Status.VALID){
				if (associativeArray[i].getElement().compareTo(element) == 0){
					index = i;
				}
			}
		}
		return index;
	}

	public int getNumberOfElementsAtEvenIndexes() {
		int counter = 0;

		for (int i = 0; i < associativeArray.length; i+=2){
			if (associativeArray[i].getStatus() == Status.VALID){
				counter++;
			}
		}
		return counter;
	}
}
