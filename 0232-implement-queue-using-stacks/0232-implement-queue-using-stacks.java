import java.util.*;
class MyQueue {

    Stack<Integer> input = new Stack<>();
    Stack<Integer> output = new Stack<>();
    public MyQueue() {
        
    }
    
    public void push(int x) {
        input.push(x);
    }
    
    public int pop() {
        if(output.isEmpty()){
            if(input.isEmpty()){
                return 0;
            }else{
                int sz = input.size();
                for(int i = 0; i<sz; i++){
                    output.push(input.pop());
                }
            }
            
        }

        return output.pop();
    }
    
    public int peek() {
        if(output.isEmpty()){
            if(input.isEmpty()){
                return 0;
            }else{
                int sz = input.size();
                for(int i = 0; i<sz; i++){
                    output.push(input.pop());
                }

            }
            
        }

        return output.peek();
    }
    
    public boolean empty() {
        if(output.isEmpty() && input.isEmpty()){
            return true;
        }else{
            return false;
        }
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