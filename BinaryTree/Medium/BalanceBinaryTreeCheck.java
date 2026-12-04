/* Structure of binary tree node
class Node {
    int data;
    Node left, right;

    Node(int d)
    {
        data = d;
        left = right = null;
    }
}*/

class Solution {


    // This Solution is a DP Sol of this Question Which Takes O(N) Times 
    public boolean isBalanced(Node root) {
        boolean[] arr = new boolean[1];
        arr[0] = true ;
        level(root , arr);
        return arr[0];
    }
    
    public int level(Node root , boolean[] arr){
        if(root == null) return 0;
        int left = level(root.left, arr);
        int right = level(root.right, arr);
        if(Math.abs(left - right) > 1) arr[0] = false ;
        return 1 + Math.max(left , right);
    }
  
    // This Solution is a Normal Sol of this Question Which Takes O(N^2) Times 
    public boolean isBalanced(Node root) {
      if(root == null) return true ;
      int left = level(root.left);
      int right = level(root.right);
      if(Math.abs(left-right) > 1) return false ;
      return true ;
    } 
  
    public int level(Node root){
      if(root == null) return 0 ;
      return 1 + Math.max(level(root.left),level(root.right));
    } 
}
