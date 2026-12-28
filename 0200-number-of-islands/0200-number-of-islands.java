import java.util.*;
class Solution {
    public int numIslands(char[][] grid) {
        //땅의 개수 구하기
        //언제 격리되었다고 판단? 상하좌우가 0일때. 대각선은 괜찮음
        //1일때 -> 인접한 1을 넣기 -> 언제 판단? 더 이상 true인 1이 없을때

        boolean[][] arr = new boolean[grid.length+2][grid[0].length+2];
        boolean[][] visited = new boolean[arr.length][arr[0].length];

        for(int i = 1; i<arr.length-1;i++){
            for(int j = 1; j<arr[0].length-1; j++){
                if(grid[i-1][j-1] == '1'){
                    arr[i][j] = true;
                }
            }
        }

        int cnt = 0;
        Queue<int[]> q = new LinkedList<>();

        for(int i = 1; i<arr.length - 1; i++){
            for(int j = 1; j<arr[0].length - 1; j++){
                if(arr[i][j] && !visited[i][j]){
                    visited[i][j] = true;
                    q.offer(new int[]{i, j});
                    cnt++;
                
                
                    while(!q.isEmpty()){
                        int[] dummy = q.poll();
                        int nx = dummy[0];
                        int ny = dummy[1];

                        //인접한 노드를 담아야 함
                        if(arr[nx][ny+1] && !visited[nx][ny+1]){
                            visited[nx][ny+1] = true;
                            q.offer(new int[]{nx, ny+1});
                        }
                        if(arr[nx][ny-1] && !visited[nx][ny-1]){
                            visited[nx][ny-1] = true;
                            q.offer(new int[]{nx, ny-1});
                        }
                        if(arr[nx-1][ny] && !visited[nx-1][ny]){
                            visited[nx-1][ny] = true;
                            q.offer(new int[]{nx-1, ny});
                        }
                        if(arr[nx+1][ny] && !visited[nx+1][ny]){
                            visited[nx+1][ny] = true;
                            q.offer(new int[]{nx+1, ny});
                        }
                    }
                }
            }
        }
        return cnt;
    }
}