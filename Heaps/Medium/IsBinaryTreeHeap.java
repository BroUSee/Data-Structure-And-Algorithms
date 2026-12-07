/*
class Node {
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
*/

class Solution {
    public boolean isHeap(Node root) {
        int count = countNode(root);
        return isHeaps(root) && isCBT(root , 0 , count);
    }
    
    private boolean isCBT(Node root , int idx , int count){
        if(root == null) return true ;
        if(idx >= count) return false;
        return isCBT(root.left , 2*idx + 1 , count) && isCBT(root.right , 2*idx + 2 , count);
    }
    
    private int countNode(Node node){
        if(node == null) return 0 ;
        return 1 + countNode(node.left) + countNode(node.right);
    }
    
    private boolean isHeaps(Node root){
        if(root == null) return true ;
        int left = root.left == null ? -1 : root.left.data ;
        int right = root.right == null ? -1 : root.right.data ;
        if(!(left <= root.data && right <= root.data)){
            return false ;
        }
        return isHeaps(root.left) && isHeaps(root.right);
    }
}
