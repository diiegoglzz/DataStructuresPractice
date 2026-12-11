package hashtables;

public class HashNode<T extends Comparable<T>>{

	T element;
	Status status;
	
	final static String OPEN_NODE_STRING = "{";
	final static String CLOSE_NODE_STRING = "}";
	final static String NODE_SEPARATOR_STRING = "|";
	final static String NULL_ELEMENT_STRING = "-";

	
	public HashNode(){
		this.status = Status.EMPTY;
		this.element = null;
	}
	
	public Status getStatus() {
		return this.status;
	}
	
	public T getElement() {
		return this.element;
	}
	
	@Override
	public String toString() {
		String state = status.getStatusInitial();
		
		String elementStr;
		if (element == null) {
			elementStr = NULL_ELEMENT_STRING;
		} else {
			elementStr = element.toString();
		}
		
		return OPEN_NODE_STRING + state +
				NODE_SEPARATOR_STRING + elementStr + CLOSE_NODE_STRING; 
	}
	
	void setElement(T element) {
		this.element = element;
	}
	
	void setStatus(Status status) {
		this.status = status;
	}
}
