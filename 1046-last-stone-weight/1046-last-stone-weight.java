import java.util.*;
class Solution {
    PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

    public int lastStoneWeight(int[] stones) {
        for(int i: stones){
            q.offer(i);
        }

        //가장 큰 두 값을 꺼냄
        //같으면 제거
        //다르면 작은거 제거. 큰건 y-x로 대체. 0이면 제거
        //언제까지?
            //하나만 남을 때 까지

        if(q.size() == 1){
            return q.poll();
        }

        while(q.size() > 1){
            int x = q.poll();
            int y = q.poll();

            if(x!=y){
                int tmp = x > y ? x - y : y - x;
                if(tmp != 0){
                    q.offer(tmp);
                }
            }
        
        }
        
        
        return q.isEmpty() ? 0 : q.poll();
    }
}