package tree;

public class AVLTree<T extends Comparable<T>> extends BSTree<T> implements Tree<T>{
	
	@Override
	protected BSTNode<T> add(BSTNode<T> currentNode, T element) {
	    return updateBalanceFactor(super.add(currentNode, element));
	}

	@Override
	protected BSTNode<T> remove(BSTNode<T> currentNode, T element) {
	    return updateBalanceFactor(super.remove(currentNode, element));
	}
	
	private BSTNode<T> singleLeftRotation(BSTNode<T> currentNode){
		BSTNode<T> newParent = currentNode.getLeft();
		
		currentNode.setLeft(newParent.getRight());
		newParent.setRight(currentNode);
		
		currentNode.updateHeight();
		newParent.updateHeight();
		
		return newParent;
	}
	
	private BSTNode<T> singleRightRotation(BSTNode<T> currentNode){
		BSTNode<T> newParent = currentNode.getRight();
		
		currentNode.setRight(newParent.getLeft());
		newParent.setLeft(currentNode);
		
		currentNode.updateHeight();
		newParent.updateHeight();
		
		return newParent;
	}
	
	private BSTNode<T> doubleLeftRotation(BSTNode<T> currentNode){
		currentNode.setLeft(singleRightRotation(currentNode.getLeft()));
		
		return singleLeftRotation(currentNode);
	}
	
	private BSTNode<T> doubleRightRotation(BSTNode<T> currentNode){
		currentNode.setRight(singleLeftRotation(currentNode.getRight()));
		
		return singleRightRotation(currentNode);
	}
	
	public BSTNode<T> updateBalanceFactor(BSTNode<T> currentNode){
		if (currentNode == null) {
			return null;
		}
		currentNode.updateHeight();
		
		if (currentNode.getBalanceFactor() > 1) {
			if (currentNode.getRight().getBalanceFactor() >= 0) {
				return singleRightRotation(currentNode);
			} else {
				return doubleRightRotation(currentNode);
			}
		}
		
		if (currentNode.getBalanceFactor() < -1) {
			if (currentNode.getLeft().getBalanceFactor() <= 0) {
				return singleLeftRotation(currentNode);
			} else {
				return doubleLeftRotation(currentNode);
			}
		}
		
		return currentNode;
	}

	/* ================= EJERCICOS DE PRACTICA PARA EL EXAMEN  ========================= */

	public int countNodesWithBalanceFactorZero(){
        return countNodesWithBalanceFactorZero(getRoot());
	}

	private int countNodesWithBalanceFactorZero(BSTNode<T> currentNode){
		int counter = 0;
		if (currentNode == null){
			return 0;
		}
		if (currentNode.getBalanceFactor() == 0){
			counter++;
		}
		return counter + countNodesWithBalanceFactorZero(currentNode.getLeft()) +
				countNodesWithBalanceFactorZero(currentNode.getRight());
	}

	public int countUnbalancedNodes(){
        return countUnbalancedNodes(getRoot());
	}

	private int countUnbalancedNodes(BSTNode<T> currentNode){
		int counter = 0;
		if (currentNode == null){
			return 0;
		}
		int balanceFactor = currentNode.getBalanceFactor();
		if (balanceFactor < -1 || balanceFactor > 1){
			counter++;
		}
		return counter + countUnbalancedNodes(currentNode.getLeft()) +
				countUnbalancedNodes(currentNode.getRight());
	}

	public int getNodeWithBalanceFactor(int balanceFactor){
        return getNodesWithBalanceFactor(getRoot(), balanceFactor);
	}

	private int getNodesWithBalanceFactor(BSTNode<T> currentNode, int balanceFactor){
		int counter = 0;
		if (currentNode == null){
			return 0;
		}
		if (currentNode.getBalanceFactor() == balanceFactor){
			counter++;
		}
		return counter
				+ getNodesWithBalanceFactor(currentNode.getLeft(), balanceFactor)
				+ getNodesWithBalanceFactor(currentNode.getRight(), balanceFactor);
	}

	public int getHeightOfNodesWithBalanceFactorZero(){
        return  getHeightOfNodesWithBalanceFactorZero(getRoot());
	}

	private int  getHeightOfNodesWithBalanceFactorZero(BSTNode<T> currentNode){
		int counter = 0;
		if (currentNode == null){
			return 0;
		}
		if (currentNode.getBalanceFactor() == 0){
			counter += currentNode.getHeight();
		}
		return counter +  getHeightOfNodesWithBalanceFactorZero(currentNode.getLeft()) +
				getHeightOfNodesWithBalanceFactorZero(currentNode.getRight());
	}

	public int countNodesWithLeftHeavySubtree(){
        return  countNodesWithLeftHeavySubtree(getRoot());
	}

	private int countNodesWithLeftHeavySubtree(BSTNode<T> currentNode){
		int counter = 0;
		if (currentNode == null){
			return 0;
		}
		if (currentNode.getBalanceFactor() < 0){
			counter++;
		}
		return counter + countNodesWithLeftHeavySubtree(currentNode.getLeft()) +
				countNodesWithLeftHeavySubtree(currentNode.getRight());
	}

	public int countNodesWithRightHeavySubtree(){
        return countNodesWithRightHeavySubtree(getRoot());
	}

	private int countNodesWithRightHeavySubtree(BSTNode<T> currentNode){
		if (currentNode == null) return 0;
        int counter = 0;
		if (currentNode.getBalanceFactor() > 0){
			counter++;
		}
		return counter + countNodesWithRightHeavySubtree(currentNode.getLeft())+
				countNodesWithRightHeavySubtree(currentNode.getRight());
	}

	public int countNodesWithSameSubtreeHeight(){
		return countNodesWithSameSubtreeHeight(getRoot());
	}

	private int countNodesWithSameSubtreeHeight(BSTNode<T> currentNode){
		if (currentNode == null) return 0;
		int counter = 0;
		if (currentNode.getBalanceFactor() == 0) counter++;
		return counter + countNodesWithSameSubtreeHeight(currentNode.getLeft()) +
				countNodesWithSameSubtreeHeight(currentNode.getRight());
	}

	public int getMaxBalanceFactor(){
		return getMaxBalanceFactor(getRoot());
	}

	private int getMaxBalanceFactor(BSTNode<T> currentNode){
		if (currentNode == null) return Integer.MIN_VALUE;
		int max = currentNode.getBalanceFactor();

		max = Math.max(max, getMaxBalanceFactor(currentNode.getLeft()));
		max = Math.max(max, getMaxBalanceFactor(currentNode.getRight()));

		return max;
	}

	public int getMinBalanceFactor(){
		return getMinBalanceFactor(getRoot());
	}

	private int getMinBalanceFactor(BSTNode<T> currentNode){
		if (currentNode == null) return Integer.MAX_VALUE;
		int min = currentNode.getBalanceFactor();

		min = Math.min(min, getMinBalanceFactor(currentNode.getLeft()));
		min = Math.min(min, getMinBalanceFactor(currentNode.getRight()));

		return min;
	}

	public int countNodesWithBalanceFactor(int balanceFactor){
		return countNodesWithBalanceFactor(getRoot(), balanceFactor);
	}

	private int countNodesWithBalanceFactor(BSTNode<T> currentNode, int balanceFactor){
		if (currentNode == null) return 0;
		int counter = 0;
		if (currentNode.getBalanceFactor() == balanceFactor){
			counter++;
		}
		return counter + countNodesWithBalanceFactor(currentNode.getLeft(), balanceFactor) +
				countNodesWithBalanceFactor(currentNode.getRight(), balanceFactor);
	}
}
