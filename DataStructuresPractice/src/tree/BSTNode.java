package tree;


public class BSTNode<T extends Comparable<T>> {
	private T element;
	private BSTNode<T> left;
	private BSTNode<T> right;
	private int height;
	@SuppressWarnings("unused")
	private int balanceFactor;
	
	public BSTNode(T value) {
		this.element = value;
		this.left = null;
		this.right = null;
		this.height = 0;
	    this.balanceFactor = 0;
	}

	public T getElement() {
		return element;
	}

	public void setElement(T element) {
		this.element = element;
	}

	public BSTNode<T> getLeft() {
		return left;
	}

	public void setLeft(BSTNode<T> left) {
		this.left = left;
	}

	public BSTNode<T> getRight() {
		return right;
	}

	public void setRight(BSTNode<T> right) {
		this.right = right;
	}
	
	public int compareTo(BSTNode<T> other) {
        return this.element.compareTo(other.element);
    }
	
	public int getHeight() {
	    return height;
	}

	public void setHeight(int height) {
	    this.height = height;
	}

	public void setBalanceFactor(int balanceFactor) {
	    this.balanceFactor = balanceFactor;
	}
	
	public void updateHeight() {

	    if (getLeft() == null && getRight() == null) {
	        height = 0;
	    } else if (getLeft() == null) {
	        height = getRight().getHeight() + 1;
	    } else if (getRight() == null) {
	        height = getLeft().getHeight() + 1;
	    } else {
	        height = Math.max(getLeft().getHeight(),
	                          getRight().getHeight()) + 1;
	    }
	}

	public int getBalanceFactor() {
	    int rightHeight = -1;
	    int leftHeight = -1;
	    if (getRight() != null) {
	        rightHeight = getRight().getHeight();
	    }
	    if (getLeft() != null) {
	        leftHeight = getLeft().getHeight();
	    }
	    return rightHeight - leftHeight;
	}

    public BSTNode<T> getç() {
        return null;
    }
}
