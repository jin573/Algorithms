import java.util.*;
class RecentCounter {
    //범위 내에 해당하는 요청 개수 반환
    Queue<Integer> sq = new LinkedList<>();
    Queue<Integer> eq = new LinkedList<>();


    public RecentCounter() {
        
    }
    
    public int ping(int t) {
        //걸쳐져 있기만 해도 요청에 해당
        //리스트에 넣고 정렬 -> 매번 정렬 필요 
        //조금 더 효율적인 방법 없을까?
        //큐?

        if(!sq.isEmpty()){
            //기존의 값 가져오기
            //조건? 기존의 시작값이 범위 내 존재 || 기존의 마지막값이 범위 내 존재 -> 유효
            //기존의 마지막 값이 t-3000보다 작으면 탈락
            while(eq.peek() < t-3000){
                sq.poll();
                eq.poll();

                if(sq.isEmpty()){
                    break;
                }
            }
        }
        
        sq.add(t - 3000);
        eq.add(t);
        
        return sq.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */