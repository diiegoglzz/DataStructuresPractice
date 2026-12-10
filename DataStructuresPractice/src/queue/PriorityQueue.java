package queue;

public interface PriorityQueue <T extends Comparable<T>>{

	void insert(T element);
	boolean isEmpty();
	int getSize();
	T extract();
}
