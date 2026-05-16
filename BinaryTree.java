// Name: Elise Fremberg
// Computing ID: kae6ja@virginia.edu
// Homework Name: HW10 - AVL
// Resources used: ChatGPT (GBT-5) for debugging
package tree;


public class BinaryTree<T> {

	protected TreeNode<T> root = null;

	/* Tree Traversal methods */

	//HINT for three traversal methods: you can call toString() on the node's
	//     data when you are executing the "root" command on a given node
	//     (e.g. curNode.data.toString() + " ";) // Note the space added at the end

	public String getInOrder() {
		return getInOrder(root); // call getInOrder starting at the root!
	}

	private String getInOrder(TreeNode<T> curNode) {
		//left - root - right
		//base case: if node is null, return an empty string
		if (curNode == null) {
			return "";
		}
		//visits left, then current, then right
		//only need a space between current and right bc if you put one between both you will have extra spaces before what you are printing
		return getInOrder(curNode.left) + curNode.data.toString() + " " +  getInOrder(curNode.right);
	}


	public String getPreOrder() {
		return getPreOrder(root); // call getPreOrder starting at the root!
	}
	private String getPreOrder(TreeNode<T> curNode) {
		//root - left - right
		//base case
		if (curNode == null) {
			return "";
		}

		//visits current node, then left node, then right
		return curNode.data.toString() + " " + getPreOrder(curNode.left) + getPreOrder(curNode.right);
	}


	public String getPostOrder() {
		return getPostOrder(root);  // call getPostOrder starting at the root!
	}
	private String getPostOrder(TreeNode<T> curNode) {
		//left - right - root
		//base case
		if (curNode == null) {
			return "";
		}

		//visits left node, then right, then current
		return getPostOrder(curNode.left) + getPostOrder(curNode.right) + curNode.data.toString() + " ";
	}


	//------------------------------------------------------------------------
	//EVERYTHING BELOW THIS POINT IS IMPLEMENTED FOR YOU
	//YOU SHOULD STILL LOOK AT THIS CODE
	//------------------------------------------------------------------------

	/* A somewhat more pretty print method for debugging */
	public void printTree() {
		printTree(this.root, 0);
		System.out.println("\n\n");
	}
	private void printTree(TreeNode<T> curNode, int indentLev) {
		if(curNode == null) return;
		for(int i=0; i<indentLev; i++) {
			if(i == indentLev - 1) System.out.print("|-----");
			else System.out.print("      ");
		}
		System.out.println(curNode.data);
		printTree(curNode.left, indentLev+1);
		printTree(curNode.right, indentLev+1);
	}

	//TODO: Look at these methods and think about how they might be useful for this assignment
	public int height() {
		return height(root);
	}

	/* Computes the height of the tree on the fly */
	protected int height(TreeNode<T> node) {
		if(node == null) return -1;
		return 1 + Math.max(height(node.left), height(node.right));
	}
}
