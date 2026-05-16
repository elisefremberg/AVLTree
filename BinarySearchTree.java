// Name: Elise Fremberg
// Computing ID: kae6ja@virginia.edu
// Homework Name: HW10 - AVL
// Resources used: ChatGPT (GBT-5) for debugging
package tree;

public class BinarySearchTree<T extends Comparable<T>> extends BinaryTree<T> implements Tree<T>{

    @Override
    public void insert(T data) {
        this.root = insert(data, root);
    }

    /**
     * Helper method for inserting recursively
     * @param data
     * @param curNode
     * @return a reference to the new root of the subtree
     */
    protected TreeNode<T> insert(T data, TreeNode<T> curNode) {
        //base case
        //if the current node is empty, create a new one
        if (curNode == null) {
            return new TreeNode<>(data);
        }

        //compare data with the current node's data
        int compare = data.compareTo(curNode.data);

        //if compare < 0, then data is smaller
        if (compare < 0) {
            //go left
            curNode.left = insert(data, curNode.left);
        }
        //if comapare < 0, data is larger
        if (compare > 0) {
            //go right
            curNode.right = insert(data, curNode.right);
        }
        //don't need to check for == 0 because we want to ignore duplicates

        return curNode;
    }


    /**
     * Returns a boolean (true of false) if the element was found in a BST
     */
    @Override
    public boolean find(T data) {
        return find(data, root);
    }

    // Helper method
    private boolean find(T data, TreeNode<T> curNode) {
        //base case
        //if you get to curNode == null, then the element is not in the BST after checkign every element
        if (curNode == null){
            return false;
        }

        //compare the data
        int compare = data.compareTo(curNode.data);

        //if == 0, then data of two match and the element is found
        if (compare == 0){
            return true;
        }
        //if < 0, then data is smaller and we need to go left
        if (compare < 0){
            return find(data, curNode.left);
        }
        //if > 0 (the only other option), then data is bigger and we need to go right
        else{
            return find(data, curNode.right);
        }
    }


    /**
     * Returns the max item in the given subtree
     */
    public T findMax() {
        return findMax(this.root);
    }

    // Helper method
    private T findMax(TreeNode<T> curNode) {
        //base case
        if (curNode == null){
            return null;
        }
        //we only need to go right because we want to find the largest element
        //basically go right until there is no more right to go to
        while (curNode.right != null){
            //update curNode so it iterates through
            curNode = curNode.right;
        }
        //return the element we stopped at in the loop
        return curNode.data;
    }

    //-----------------------------------------------------------------------------
    //THE METHOD BELOW IS PARTIALLY IMPLEMENTED
    //YOU NEED TO COMPLETE THE IMPLEMENTATION
    //-----------------------------------------------------------------------------

    @Override
    public void remove(T data) {
        this.root = remove(data, root); // Call remove at the root of the tree
    }

    protected TreeNode<T> remove(T data, TreeNode<T> curNode) {
        /* Note the use of compareTo() in the solution! */

        // first check if the node to be inserted is null, if so return the node
        if(curNode == null) return curNode;


            // if item I want to remove is smaller than the data of the current node...
        else if (data.compareTo(curNode.data) < 0) {
            // recursively call remove on LEFT subtree
            /* TODO: insert code here */
            //if < 0, then data is smaller so we need to go left
            curNode.left = remove(data, curNode.left);

        }
        // if item I want to remove is larger than the data of the current node...
        else if (data.compareTo(curNode.data) > 0) {
            // recursively call remove on RIGHT subtree
            /* TODO: insert code here */
            //if data is bigger, move recursively rightwards
            curNode.right = remove(data, curNode.right);

        }
        /* Found item to remove, time to remove */
        else {
            /* Case 1: node is a leaf, return null */
            //no children which means there is nothing to the left or right (hit the end of the branch)
            if (curNode.left == null && curNode.right == null) {
                //return null
                return null;
            }
            /* Case 2A: else if node only has a left child, then return left child */
            //if only right is null then left has value
            else if (curNode.right == null){
                return curNode.left;
            }
            /* Case 2B: else if node only has a right child, then return right child */
            else if (curNode.left == null){
                return curNode.right;
            }
            /* Case 3: else (node has 2 children) so:
               UNCOMMENT CODE BELOW AND PUT IN APPROPRIATE SPOT */

            T toDel = findMax(curNode.left);  // find inorder predecessor (max of left child)
            curNode.data = toDel;		  // copy value from inorder predecessor to node
            curNode.left = remove(toDel, curNode.left);  // delete the inorder predecessor
            return curNode;

        }
        return curNode;
    }


}
