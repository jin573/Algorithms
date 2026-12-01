import java.util.*;
class MyStack {

    Queue<Integer> input = new LinkedList<>();
    Queue<Integer> output = new LinkedList<>();

    public MyStack() {
        
    }
    
    public void push(int x) {
        if(input.isEmpty()){
            output.add(x);
        }else{
            input.add(x);
        }
    }
    
    public int pop() {
        if(output.isEmpty()){
            int sz = input.size();

            for(int i = 0; i<sz; i++){
                if(i == sz - 1){
                    return input.poll();
                }

                output.add(input.poll());
            }
        }else{
            int sz = output.size();

            for(int i = 0; i<sz; i++){
                if(i == sz - 1){
                    return output.poll();
                }

                input.add(output.poll());
            }
        }

        return 0;
    }
    
    public int top() {
        int ans = 0;

        if(output.isEmpty()){
            int sz = input.size();

            for(int i = 0; i<sz; i++){
                if(i == sz - 1){
                    ans = input.peek();
                }

                output.add(input.poll());
            }
        }else{
            int sz = output.size();

            for(int i = 0; i<sz; i++){
                if(i == sz - 1){
                    ans = output.peek();
                }

                input.add(output.poll());
            }
        }

        return ans;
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
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */