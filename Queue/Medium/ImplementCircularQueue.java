class MyCircularQueue {
    int size = 0 ;
    int front = 0 , rear = -1 ;
    int[] queue ;
    int cap ;
    public MyCircularQueue(int k) {
        queue = new int[k];
        cap = queue.length;
    }
    
    public boolean enQueue(int value) {
        if(size == queue.length) return false ;
        rear = (rear + 1) % cap;
        queue[rear] = value ;
        size++ ;
        return true ;
    }
    
    public boolean deQueue() {
        if(size == 0) return false ;
        front = (front + 1) % cap;
        size-- ;
        return true ;
    }
    
    public int Front() {
        int temp = size == 0 ? -1 : queue[front];
        return temp ;
    }
    
    public int Rear() {
        int temp = size == 0 ? -1 : queue[rear];
        return temp ;
    }
    
    public boolean isEmpty() {
        return size == 0 ;
    }
    
    public boolean isFull() {
        return size == queue.length ;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */
