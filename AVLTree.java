// Name: Elise Fremberg
// Computing ID: kae6ja@virginia.edu
// Homework Name: HW10 - AVL
// Resources used: ChatGPT (GBT-5) for debugging, https://www.geeksforgeeks.org/dsa/introduction-to-avl-tree/# <-- to just help with the logic of AVL trees

package tree;

/**
 * Self-balancing AVL Tree
 * @author CS 2100 Team
 *
 * @param <T>
 */
 
public class AVLTree<T extends Comparable<T>> extends BinarySearchTree<T>{
	
	@Override
	public void insert(T data) {
		this.root = insert(data, this.root);
	}
	protected TreeNode<T> insert(T data, TreeNode<T> curNode) {
		//first, insert like a normal BST
		//if null then create a new node
		if (curNode == null){
			return new TreeNode<>(data);
		}


		//make a variable to hold the compareTo number
		int compare = data.compareTo(curNode.data);

		//if when compared, the data we are inserting is less than the data of the current node we are at, we need to move left
		if (compare < 0){
			curNode.left = insert(data, curNode.left);
		}
		//if the data is greater than we need to move right
		else if (compare > 0){
			curNode.right = insert(data, curNode.right);
		}
		//if compare is not greater/less than zero then the two values are duplicates, so we don't insert and ignore it
		else{
			return curNode;
		}

		//update the height of the current node
		curNode.height = 1 +  Math.max(height(curNode.left), height(curNode.right));

		//balance the node if necessary
		return balance(curNode);
	}

	
	@Override
	public void remove(T data) {
		/* Call remove starting at the root of the tree */
		this.root = remove(data, this.root);
	}
	protected TreeNode<T> remove(T data, TreeNode<T> curNode) {
		/* Call BST remove before balancing, use “super” to achieve this */
		curNode = super.remove(data,  curNode);
		
		/* Handle the case when remove returns null */
		if(curNode == null) return null;
		
		/* update the height of this node if necessary (if no change, that’s OK) */
		curNode.height = Math.max(height(curNode.left), height(curNode.right))+1;
		
		/* rotate if necessary (call balance() method to balance the node) */
		curNode = this.balance(curNode);
		
		return curNode;
	}

	
	/**
	 * Balances the given node. Assumes it is the lowest unbalanced node if unbalanced
	 * @param curNode
	 * @return
	 */
	private TreeNode<T> balance(TreeNode<T> curNode) {
		//create a variable to hold the balance factor of curNode
		int balFac = balanceFactor(curNode);

		//if it is a left heavy subtree:
		// balFac is left - right so if > 1 then left > right
		if (balFac > 1){
			//check if its left-right
			//since left - right, if it is l-r then the balance factor would be negative
			if (balanceFactor(curNode.left) < 0){
				//perform left rotation on left child (now left-left)
				curNode.left = rotateLeft(curNode.left);
			}
			//for left-left, perform right rotation
			return rotateRight(curNode);
		}

		//now check if its right heavy
		if (balFac < -1){
			//check if its right-left
			if (balanceFactor(curNode.right) > 0){
				//perform right rotation of right child (not right-right)
				curNode.right = rotateRight(curNode.right);
			}
			//for right-right, perform left rotation
			return rotateLeft(curNode);
		}

		//if neither of those are true then it is already balanced and no further action needed
		return curNode;

	}
	
	private TreeNode<T> rotateRight(TreeNode<T> curNode) {
		//this will be the new root after rotation
		TreeNode <T> newRoot = curNode.left;
		//temporarily storing the right subtree of new Root so we don't lose it during the rotation
		TreeNode <T> temp = newRoot.right;

		//rotation:
		//make the current node the right of the newRoot
		newRoot.right = curNode;

		//attach temp (the old right of newRoot) as left child of curNode
		curNode.left = temp;

		//update the height of curNode after the rotation
		curNode.height = 1 + Math.max(height(curNode.left), height(curNode.right));

		//update height of newRoot after the rotation
		newRoot.height = 1 + Math.max(height(newRoot.left), height(newRoot.right));

		//return newRoot
		return newRoot;

	}
	
	private TreeNode<T> rotateLeft(TreeNode<T> curNode){
		//the new root will be the right child of current node
		TreeNode<T> newRoot = curNode.right;
		//temporarily storing the left subtree of newRoot so it doesn't get forgotten
		TreeNode <T> temp = newRoot.left;

		//rotation:
		//make current node the left child of newRoot
		newRoot.left = curNode;

		//attach temp (original left subtree of newRoot) as right child of curNode
		curNode.right = temp;

		//update the height of curNode after rotation
		curNode.height = 1 + Math.max(height(curNode.left), height(curNode.right));

		//update newRoot height
		newRoot.height = 1 + Math.max(height(newRoot.left), height(newRoot.right));

		//return newROot, the root of the rotated subtree
		return newRoot;

	}
	
	private int balanceFactor(TreeNode<T> node) {
		//if the node is null, the balance factor is 0
		if (node == null){
			return 0;
		}

		//returns the difference in height between left and right subtrees
		return height(node.left) - height(node.right);
	}
	
	
}
