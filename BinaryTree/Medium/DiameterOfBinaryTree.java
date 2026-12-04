/*Structure of binary tree Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
};*/

class Solution {
  
    // This Code is Optimise Sol of This Question And its TC is O(N)
    public int diameter(Node root) {
        int[] arr = new int[1];
        level(root , arr);
        return arr[0] ;
    }
    
    public int level(Node root , int[] arr){
        if(root == null) return 0 ;
        int left = level(root.left , arr);
        int right = level(root.right , arr);
        if(left + right > arr[0]) arr[0] = left + right;
        return 1 + Math.max(left , right);
    }
}
