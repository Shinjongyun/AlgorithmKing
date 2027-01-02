import java.util.*;

class Solution {
    
    static int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0 , -1}};
    static int n, m;
    static boolean[][] visited ;
    static boolean[][] visited1;
    static int answer = Integer.MAX_VALUE;
    static int[][] maze;
    
    public int solution(int[][] maze) {
        n = maze.length; 
        m = maze[0].length;
        this.maze = maze;
        
        int startX = 0, endX = 0, startY = 0, endY = 0, startX1 = 0, endX1 = 0, endY1 = 0, startY1 = 0; 
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                int cur = maze[i][j]; 
                if(cur == 1){
                    startX = i; 
                    startY = j;
                }
                if(cur == 2){
                    startX1 = i; 
                    startY1 = j;
                }
                if(cur == 3){
                    endX = i;
                    endY = j;
                }
                if(cur == 4){
                    endX1 = i;
                    endY1 = j;
                }
            }
        }
        
        visited = new boolean [n][m]; 
        visited1 = new boolean [n][m]; 
        visited[startX][startY] = true;
        visited1[startX1][startY1] = true;
        dfs(startX, startY, startX1, startY1, 0, false, false, endX, endY, endX1, endY1);
        
        if(answer == Integer.MAX_VALUE) return 0;
        return answer;
    }
    
    public static void dfs (int x, int y, int x1, int y1, int turn, boolean done, boolean done1, int endX, int endY, int endX1, int endY1){
        
        if(x == endX && y == endY) done = true; 
        if(x1 == endX1 && y1 == endY1) done1 = true;
            
        if(done && done1){
            answer = Math.min(turn, answer);
            return;
        }
        
        for(int i=0; i<4; i++){
            int nx = x + dir[i][0];
            int ny = y + dir[i][1]; 
            
            if(nx<0 || ny<0 || nx>=n || ny>=m) continue; 
            if(maze[nx][ny] == 5) continue; 
            if(done) {
                nx = x; 
                ny = y;
            }
            else if(visited[nx][ny]) continue;
            
            for(int j=0; j<4; j++){
                int nx1 = x1 + dir[j][0]; 
                int ny1 = y1 + dir[j][1]; 
                
                if(nx1<0 || ny1<0 || nx1>=n || ny1>=m) continue; 
                if(maze[nx1][ny1] == 5) continue; 
                if(done1) {
                    nx1 = x1; 
                    ny1 = y1;
                }
                else if(visited1[nx1][ny1]) continue;
                
                // 같은 칸
                if(nx == nx1 && ny == ny1) continue;
                
                // 자리 체인지
                if(nx == x1 && ny == y1 && nx1 == x && ny1 == y) continue;
                
                visited[nx][ny] = true; 
                visited1[nx1][ny1] = true;
                dfs(nx, ny, nx1, ny1, turn + 1, done, done1, endX, endY, endX1, endY1);
                visited[nx][ny] = false; 
                visited1[nx1][ny1] = false;
            }
        } 
    }
}