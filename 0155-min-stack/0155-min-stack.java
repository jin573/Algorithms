import java.util.*;
class MinStack {

    Stack<Integer> st = new Stack<>();
    Stack<Integer> min_st = new Stack<>();

    public MinStack() {
        
    }
    
    public void push(int value) {
        st.push(value);

        if(min_st.isEmpty()){
            min_st.push(value);
        }else{
            min_st.push(Math.min(min_st.peek(), value));
        }
    }
    
    public void pop() {
        st.pop();
        min_st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
     //1. min 이라는 임시 변수를 두고 함수가 push 될 때 마다 값을 비교하기
     //-> pop 되는 부분에서는 check 안되어서 없는 원소가 return 될 수도 있음.
     //2. pop 될 때도 check?
     //-> 만약 pop 되는 value가 min이 아니면 return
     //-> min 이라면? -> 스택에서 min과 동일한 값이 있는지 확인하고, 없을 경우에는 min 업데이트. 있을 경우에는 유지
     //3. 스택을 두 개 이용

        return min_st.peek();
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