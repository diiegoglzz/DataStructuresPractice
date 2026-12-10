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
}
