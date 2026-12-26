import java.util.*;
class Solution {
    public int findKthLargest(int[] nums, int k) {
        //중복 허용
        //k 번째로 큰 수 찾기
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

        for(int i : nums){
            q.offer(i);
        }

        int ans=0;
        for(int i=0; i<k ; i++){
            ans = q.poll();
        }

        return ans;
    }

}