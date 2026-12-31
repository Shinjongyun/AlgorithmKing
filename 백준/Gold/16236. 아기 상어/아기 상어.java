import java.util.*;
import java.io.*;

class Main{
    
    static int baby = 2; 
    static int n;
    static int bX, bY;
    static int answer = 0;
    static int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    static int eat = 0;
    
    public static void main (String[] args) throws Exception{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 
        n = Integer.parseInt(br.readLine()); 
        int[][] grid = new int [n][n]; 
        PriorityQueue<int []> pq = new PriorityQueue<>((a, b) -> {
                if(a[1] == b[1]){
                    if(a[2] == b[2]){
                        return a[3] - b[3];
                    }
                    return a[2] - b[2];
                }
                return a[1] - b[1];
        });
        
        for(int i=0; i<n; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j=0; j<n; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
                if(grid[i][j] == 9){
                    bX = i;
                    bY = j;
                }
            }
        }
        
        int[][] dist = new int [n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                dist[i][j] = -1;
            }
        }
        
        Queue<int []> q1 = new LinkedList<>(); 
        q1.add(new int[] {bX, bY, 0}); 
        dist[bX][bY] = 0;
        
        while(!q1.isEmpty()){
            int[] cur = q1.poll(); 
            int x = cur[0]; 
            int y = cur[1];
            
            for(int i=0; i<4; i++){
                int nx = x + dir[i][0];
                int ny = y + dir[i][1]; 
                
                if(nx<0 || ny<0 || nx>=n || ny>= n || grid[nx][ny] > baby || dist[nx][ny] != -1) continue;
                q1.add(new int[] {nx, ny, cur[2] + 1});
                dist[nx][ny] = dist[x][y] + 1;
            }
        }
        
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] != 0 && grid[i][j] != 9){
                    pq.add(new int[] {grid[i][j], dist[i][j], i, j});
                }
            }
        }
        
        while(!pq.isEmpty()){
            
            // 1
            if (pq.peek()[0] >= baby || pq.peek()[1] == -1) {
                pq.poll();
                continue;
            }

            
            int[] cur = pq.poll();
             
            answer += cur[1];
            int x = cur[2];
            int y = cur[3];
            eat++;

            if (eat == baby) {
                baby++;
                eat = 0;
            }
            grid[bX][bY] = 0;
            bX = x;
            bY = y;
            grid[x][y] = 0;
            grid[bX][bY] = 9;
            
            while(!pq.isEmpty()){
                pq.poll();
            }
            dist = new int[n][n]; 
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    dist[i][j] = -1;
                }
            }
            Queue<int []> q = new LinkedList<>(); 
            q.add(new int[] {bX, bY, 0}); 
            dist[bX][bY] = 0;
        
            while(!q.isEmpty()){
                int[] now = q.poll(); 
                int x1 = now[0]; 
                int y1 = now[1];
            
                for(int i=0; i<4; i++){
                    int nx = x1 + dir[i][0];
                    int ny = y1 + dir[i][1]; 
                
                    if(nx<0 || ny<0 || nx>=n || ny>= n || grid[nx][ny] > baby || dist[nx][ny] != -1) continue;
                    q.add(new int[] {nx, ny, dist[x1][y1] + 1});
                    dist[nx][ny] = dist[x1][y1] + 1;
                }
            }
        
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    if(grid[i][j] != 0 && grid[i][j] != 9){
                        pq.add(new int[] {grid[i][j], dist[i][j], i, j});
                    }
                }
            }
        }
        System.out.print(answer);
    }
}