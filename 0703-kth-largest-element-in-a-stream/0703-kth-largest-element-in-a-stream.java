import java.util.*;
class KthLargest {

    PriorityQueue<Integer> q = new PriorityQueue<>();

    int target;
    public KthLargest(int k, int[] nums) {
        target = k;

        for(int i : nums){
            q.add(i);

            if(q.size() > target){
                q.poll();
            }
        }    
    }
    
    public int add(int val) {

        q.add(val);

        if(q.size() > target){
            q.poll();
        }

        return q.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */