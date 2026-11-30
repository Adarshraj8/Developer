class MinStack {
  
   Stack<Integer> s;
   int minEle;
    public MinStack() {
        s = new Stack<Integer>();
        minEle = Integer.MAX_VALUE;
    }
    
    public void push(int value) {
        
        if(value<=minEle){
            s.push(minEle);
            minEle=value;
        }
        s.push(value);
    }
    
    public void pop() {
        
        if(s.isEmpty())
        return;
        int poped = s.pop();
        if(poped==minEle){
            minEle=s.pop();
        }
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        if(s.isEmpty())
        return -1;
        return minEle;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */