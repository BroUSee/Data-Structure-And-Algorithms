class MyQueue {

    Stack<Integer> stack ;
    Stack<Integer> helper ;
    public MyQueue() {
        stack = new Stack<>();
        helper = new Stack<>();
    }
    
    public void push(int x) {
        stack.push(x);
    }
    
    public int pop() {
        if(helper.size() != 0) return helper.pop();
        while(!stack.isEmpty()){
            helper.push(stack.pop());
        }
        return helper.pop();
    }
    
    public int peek() {
        if(helper.size() != 0) return helper.peek();
        while(!stack.isEmpty()){
            helper.push(stack.pop());
        }
        return helper.peek();
    }
    
    public boolean empty() {
        return helper.size() == 0 && stack.size() == 0 ;
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */
