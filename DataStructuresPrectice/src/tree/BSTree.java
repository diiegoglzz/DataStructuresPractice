package tree;


public class BSTree <T extends Comparable<T>> implements Tree<T>{

	private BSTNode<T> root;
	
	public BSTree() {
		this.root = null;
	}

	public BSTNode<T> getRoot() {
		return root;
	}

	public void setRoot(BSTNode<T> root) {
		this.root = root;
	}
	
	
	
	protected BSTNode<T> add(BSTNode<T> currentNode, T element) {

	    if (currentNode == null) {
	        return new BSTNode<>(element);
	    }

	    int compare = element.compareTo(currentNode.getElement());

	    if (compare == 0) {
	        throw new IllegalArgumentException("No duplicates are allowed");
	    }

	    if (compare < 0) {
	        currentNode.setLeft(add(currentNode.getLeft(), element));
	        currentNode.updateHeight();
	    }

	    if (compare > 0) {
	        currentNode.setRight(add(currentNode.getRight(), element));
	        currentNode.updateHeight();
	    }

	    return currentNode;
	}
	
	public void add(T element) {
		checkNull(element);
		
		root = add(root, element);
	}
	
	public boolean search(T element) {
		checkNull(element);
		
		return search(root, element);
	}

	private boolean search(BSTNode<T> currentNode, T element) {
		if (currentNode == null) {
			return false;
		}
		int comp = element.compareTo(currentNode.getElement());
		
		if (comp == 0) {
			return true;
		}
		
		if (comp < 0) {
			return search(currentNode.getLeft(), element);
		}
		
		else {
			return search(currentNode.getRight(), element);
		}
	}
	
	
	public String preorderTraversal(NodeFormat nodeFormat) {
		if (root == null) {
			return nodeFormat.formatNullNode();
		}
		return preorderTraversal(root, nodeFormat);
	}
	
	
	
	private String preorderTraversal(BSTNode<T> currentNode, NodeFormat nodeFormat) {
		if (currentNode == null) {
			return nodeFormat.formatNullNode();
		}
		
		return nodeFormat.format(currentNode) + 
				preorderTraversal(currentNode.getLeft(), nodeFormat) +
				preorderTraversal(currentNode.getRight(), nodeFormat);
	}
	
	@Override
	public String preorderTraversal() {
		return preorderTraversal(NodeFormat.BASIC);
	}
	
	@Override
	public String preorderTraversalHeight() {
		return preorderTraversal(NodeFormat.HEIGHT);
	}
	
	// verification methods
	private void checkNull(T element) {
		if (element == null) {
			throw new NullPointerException();
		}
	}

	@Override
	public String preorderTraversalHeightAndBalanceFactor() {
		return preorderTraversal(NodeFormat.HEIGHT_AND_BALANCE_FACTOR);
	}
	
	public BSTNode<T> getMaxNode(BSTNode<T> currentNode){
		if (currentNode == null) {
			throw new NullPointerException();
		}
		if (currentNode.getRight() == null) {
			return currentNode;
		} else {
			return getMaxNode(currentNode.getRight());
		}
	}
	
	protected BSTNode<T> remove(BSTNode<T> currentNode, T element){
		if (currentNode == null) {
			throw new IllegalArgumentException();
		}
		int compare = element.compareTo(currentNode.getElement());
		if (compare < 0) {
			currentNode.setLeft(remove(currentNode.getLeft(), element));
			currentNode.updateHeight();
		}
		else if (compare > 0) {
			currentNode.setRight(remove(currentNode.getRight(), element));
			currentNode.updateHeight();
		} else {
			if (currentNode.getLeft() == null) {
				currentNode.updateHeight();
				return currentNode.getRight();
			}
			if (currentNode.getRight() == null) {
				currentNode.updateHeight();
				return currentNode.getLeft();
			}
			
			BSTNode<T> predecessor = getMaxNode(currentNode.getLeft());
			currentNode.setElement(predecessor.getElement());
			currentNode.setLeft(remove(currentNode.getLeft(), predecessor.getElement()));
		}
		
		return currentNode;
	}
	
	public void remove(T element) {
		checkNull(element);
		
		root = remove(root, element);
	}
	/* ================= EJERCICOS DE PRACTICA PARA EL EXAMEN  ========================= */
	
	public int size() {
		return size(root);
	}
	
	private int size(BSTNode<T> currentNode) {
		if (currentNode == null) {
			return 0;
		}
		
		return 1 + size(currentNode.getLeft()) + size(currentNode.getRight());
	}
	
	public int countLeaves() {
		return countLeaves(root);
	}
	
	private int countLeaves(BSTNode<T> currentNode) {
		if (currentNode == null) {
			return 0;
		}
		
		if (currentNode.getLeft() == null && 
				currentNode.getRight() == null) {
			return 1;
		}
		
		return countLeaves(currentNode.getLeft()) + countLeaves(currentNode.getRight());
	}
	
	public BSTNode<T> getMinNode(BSTNode<T> currentNode){
		if (currentNode == null) {
			throw new NullPointerException();
		}
		if (currentNode.getLeft() == null) {
			return currentNode;
		}else {
			return getMinNode(currentNode.getLeft());
		}
	}
	
	public int countNodesWithOneChild() {
		return countNodesWithOneChild(root);
	}
	
	private int countNodesWithOneChild(BSTNode<T> currentNode) {
		if (currentNode == null) {
			return 0;
		}
		
		if (currentNode.getLeft() == null &&
				currentNode.getRight() != null ||
				currentNode.getLeft() != null &&
				currentNode.getRight() == null ) {
			return 1;
		}
		
		return countNodesWithOneChild(currentNode.getLeft()) + countNodesWithOneChild(currentNode.getRight());
	}
	
	public int getDepth() {
		return getDepth(root);
	}

	private int getDepth(BSTNode<T> currentNode) {
		if (currentNode == null) {
			return -1;
		}
		if (currentNode.getLeft() == null && currentNode.getRight() == null) {
			return 0;
		} else {
			return Math.max(getDepth(currentNode.getLeft()), getDepth(currentNode.getRight())) + 1;
		}
	}
	
	public int countNodesAtLevel(int level) {
		if (level < 0) {
			throw new IllegalArgumentException();
		}
		return countNodesAtLevel(root, level);
	}
	
	private int countNodesAtLevel(BSTNode<T> currentNode, int level) {
		if (currentNode == null) {
			return 0;
		}
		if (level == 0) {
			return 1;
		}
		return countNodesAtLevel(currentNode.getRight(), level-1) + 
				countNodesAtLevel(currentNode.getLeft(), level-1);
	}
	
	
	
	
	
	
	
}