public class BinaryTreesB {  
    static class Node {
        int data;
        Node left,right;
        
        public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
        }
    }
    
    public static int height(Node root){ // height of a tree
        if(root == null){
            return 0;
        }
        int lh=height(root.left);
        int rh=height(root.right);
        return Math.max(lh, rh)+1;
    }

    public static int diameter(Node root){ // diameter of a tree.    --- Approach 1
        if(root == null) return 0;
        int leftDiameter = diameter(root.left);
        int leftHeight= height(root.left);
        int rightDiameter = diameter(root.right);
        int rightHeight = height(root.right);
        int selfDiameter = leftHeight+rightHeight+1;
        return Math.max(selfDiameter,(Math.max(rightDiameter, leftDiameter)));
    }



    public static void main(String[] args) {
        
    }
}


// same tree leetcode 100
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q==null) return true;
        if(p == null || q == null) return false;

        return (p.val == q.val) && isSameTree(p.left,q.left) && isSameTree(p.right,q.right);
    }
}

// leetcode -- 110. Balanced Binary Tree
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }
    public int height(TreeNode root){
        if(root == null) return 0;
        int lh =height(root.left);
        int rh =height(root.right);
        if(lh == -1 || rh == -1 || Math.abs(lh - rh) > 1) return -1;
        return Math.max(lh,rh)+1;
    }
}



// leetcode -- 572. Subtree of Another Tree

public boolean isidentical(TreeNode root,TreeNode subRoot){
    if(node == null && subRoot == null) return true;
    if(node == null || subRoot == null || node.data != subRoot.data) return false;
    if(!isidentical(root.left, subRoot.left)) return false;
    if(isidentical(root.right, subRoot.right)) return false;
    return true;
}

public boolean isSubTree(TreeNode root,TreeNode subRoot){
    if(root == null) return false;

    if(root.data == subRoot.data){
        if(isidentical(root,subRoot)){
            return true;
        }
    }
    return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
}

// top view of a tree leetcode---199
class Solution {
    List<Integer> result = new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return result;
    }

    private void dfs(TreeNode node, int level) {
        if (node == null) return;

        if (level == result.size()) {
            result.add(node.val);
        }

        dfs(node.right, level + 1);
        dfs(node.left, level + 1);
    }
}
