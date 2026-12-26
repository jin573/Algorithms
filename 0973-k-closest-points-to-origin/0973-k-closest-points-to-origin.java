import java.util.*;
class Solution {

    PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
    HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();

    public int[][] kClosest(int[][] points, int k) {
        //루트(x*x + y*y)  가 작은거 반환 -> 루트 안 비교하는거라 안써도 될듯..?
        //k개 반환?

       //k개 만큼만 큐에 넣어두기
       //작은 값만 남겨야 하니까 최대 힙으로 구성
       //원본 배열은 어디에? -> 우선 map에 저장. 

        for(int i = 0; i<points.length; i++){
            int[] arr = points[i];

            int num = (arr[0]*arr[0]) + (arr[1]*arr[1]);

            q.offer(num);
            if(map.containsKey(num)){
                ArrayList<int[]> list = map.get(num);
                list.add(arr);
            }else{
                ArrayList<int[]> dummy = new ArrayList<>();
                dummy.add(arr);
                map.put(num, dummy);
            }

            if(q.size() > k){
                q.poll();
            }
        }

        //q에 들은 값만큼 list 꺼내오기
        ArrayList<int[]> res = new ArrayList<>();

        for(int i : q){

            if(map.containsKey(i)){
                ArrayList<int[]> ans = map.get(i); 
                for(int[] l : ans){
                    res.add(l);
                }
                                            
                map.remove(i);
            }
        } 

        return res.toArray(new int[0][]);

    }
}