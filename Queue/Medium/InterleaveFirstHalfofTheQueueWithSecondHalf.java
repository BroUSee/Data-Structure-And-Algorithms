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
