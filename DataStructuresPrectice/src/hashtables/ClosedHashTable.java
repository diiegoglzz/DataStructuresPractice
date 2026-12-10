package hashtables;


public class ClosedHashTable<T> extends AbstractHashTable<T> implements HashTable<T>{

	HashNode<T>[] associativeArray;
	HashStrategy hashStrategy;
	int previousPrimeNumber;
	
	final static String INDEX_SEPARATOR_STRING = ":";
	final static String NODE_SPACING_STRING = "   ";
	
	
	public ClosedHashTable(int capacityB, HashStrategy hashStrategy) {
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
	    
	    previousPrimeNumber = getPreviousPrimeNumber(capacityB);
	}
	
	@Override
	public boolean add(T element) {
		// TODO Auto-generated method stub
		return false;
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
}
