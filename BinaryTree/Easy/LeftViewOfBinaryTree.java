/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = this.right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> leftView(Node root) {
         ArrayList<Integer> arr = new ArrayList<>();
        helper(root , arr , 0);
        return arr ;
    }

    public void helper(Node root , ArrayList<Integer> arr , int num){
        if(root == null) return ;
        if(num < arr.size()) arr.set(num , root.data);
        else arr.add(root.data);
        helper(root.right , arr , num + 1);
        helper(root.left , arr , num + 1);
    }
}
