import java.util.*;
import java.io.*;

class Main{
    
    static int n; 
    static int m;
    static int[][] grid; 
    static int remain = 0;
    static int last = 0;
    static int[][] dir = {{0, -1}, {0, 1}, {1, 0}, {-1, 0}};
    
    public static void main(String[] args) throws Exception{
    
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()); 
        
        n = Integer.parseInt(st.nextToken()); 
        m = Integer.parseInt(st.nextToken()); 
        
        grid = new int [n][m]; 
        
        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine()); 
            for(int j=0; j<m; j++){
                grid[i][j] = Integer.parseInt(st.nextToken()); 
                if(grid[i][j] != 0) remain++;
            }
        }
        
        int time = 0;
        while(true){
            
            if(remain == 0) break;
            
            boolean[][] melt = new boolean [n][m];
            // 녹여야 될 놈 췍
            
            boolean[][] visited = new boolean[n][m];
            Queue<int []> q = new LinkedList<>(); 
            visited[0][0] = true; 
            q.add(new int [] {0, 0}); 
                        
           while(!q.isEmpty()){
               int[] cur = q.poll(); 
                            
                   for(int d=0; d<4; d++){
                       int nx = cur[0] + dir[d][0];
                       int ny = cur[1] + dir[d][1]; 
                                
                       if(nx<0 || ny<0 || nx>=n || ny>=m || grid[nx][ny] == 1 || visited[nx][ny]) continue;
                   
                       q.add(new int[] {nx, ny}); 
                       visited[nx][ny] = true;
                   }
            }    

            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){ 
                    if(grid[i][j] != 0){
                        
                        boolean flag = false;
                        for(int d=0; d<4; d++){
                            int nx = i + dir[d][0]; 
                            int ny = j + dir[d][1]; 
                            
                            if(nx<0 || ny<0 || nx>=n || ny>=m || flag) continue;
                            
                            if(visited[nx][ny]) flag = true;
                        }
                        if(flag) melt[i][j] = true;
                    }
                }
            }
            
            last = remain;
            
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    if(melt[i][j]){
                        grid[i][j] = 0; 
                        remain--;
                    }
                }
            }
            time++;
        }
        
        System.out.println(time);
        System.out.print(last);
    }
}