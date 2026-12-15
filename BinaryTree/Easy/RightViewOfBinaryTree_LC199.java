/**
 * Definition for a binary tree TreeNode.
 * public class TreeTreeNode {
 *     int val;
 *     TreeTreeNode left;
 *     TreeTreeNode right;
 *     TreeTreeNode() {}
 *     TreeTreeNode(int val) { this.val = val; }
 *     TreeTreeNode(int val, TreeTreeNode left, TreeTreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        ArrayList<Integer> arr = new ArrayList<>();
        helper(root , arr , 0);
        return arr ;
    }
    
    public void helper(TreeNode root , ArrayList<Integer> arr , int num){
        if(root == null) return ;
        if(num < arr.size()) arr.set(num , root.val);
        else arr.add(root.val);
        helper(root.left , arr , num + 1);
        helper(root.right , arr , num + 1);
    }
}
