class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        Queue<Integer> temp = new LinkedList<>();
        int size = q.size() / 2 ;
        while(size-- > 0){
            temp.add(q.remove());
        }
        size = temp.size() ;
        while(size-- > 0){
            q.add(temp.remove());
            q.add(q.remove());
        }
    }
}


// Aproach 2 For medium Level 
class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        Stack<Integer> temp = new Stack<>();
        int size = q.size() / 2 ;
        
        // Put N / 2 Element in Stack
        while(size-- > 0) temp.push(q.remove());
        
        //Put N/2 Element From Stack to Queue
        while(!temp.isEmpty()) q.add(temp.pop());
        
        // Put N / 2 Element in Stack
        size = q.size() / 2 ;
        while(size-- > 0) temp.push(q.remove());
        
        // Put Element 1 By 1 & Also remove element 1 by 1 from Queue
        size = temp.size();
        while(size-- > 0){
            q.add(temp.pop());
            q.add(q.remove());
        }
        
        while(!q.isEmpty()) temp.push(q.remove());
        
        while(!temp.isEmpty()) q.add(temp.pop());
    }
}
