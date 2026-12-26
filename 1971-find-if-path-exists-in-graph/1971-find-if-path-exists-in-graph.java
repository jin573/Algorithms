import java.util.*;
class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];

        //큐로 bfs?
        //문제는 x,y y,x 가 아니라 x,y 만 저장되어 있음

        List<Integer>[] graph = new ArrayList[n];
        for(int i = 0; i<n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] i : edges){
            int x = i[0];
            int y = i[1];

            graph[x].add(y);
            graph[y].add(x);
        }

        q.offer(source);
        visited[source] = true;

        while(!q.isEmpty()){

            //q에서 원소 꺼냄
            int dummy = q.poll();

            if(dummy == destination){
                return true;
            }
            //y 값이랑 연결된 원소를 넣음
            for(int next : graph[dummy]){
                
                if(!visited[next]){
                    q.offer(next);
                    visited[next] = true;
                }
            }
        }


        return false;
    }
}