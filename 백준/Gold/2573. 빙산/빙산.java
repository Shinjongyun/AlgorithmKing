import java.util.*; 
import java.io.*;

class Main{
    
    static int n, m;
    static int[][] grid;
    static int[][] ocean;
    static int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    
    public static void main(String [] args) throws Exception{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()); 
        
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        grid = new int [n][m];
        ocean = new int [n][m];
        
        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine()); 
            for(int j=0; j<m; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                int g = grid[i][j];
                if(g != 0){
                    for(int d=0; d<4; d++){
                        int nx = i + dir[d][0]; 
                        int ny = j + dir[d][1];
                        
                        if(nx<0 || ny<0 || nx>=n || ny>= m) continue; 
                        
                        if(grid[nx][ny] == 0) ocean[i][j]++;
                    }
                }
            }
        }
        
        int time = 0;
        while(true){
            
            // 검증
            int dong = 0;
            Queue<int []> q = new LinkedList<>(); 
            boolean[][] visited = new boolean[n][m]; 
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    if(grid[i][j] != 0 && !visited[i][j]){
                        dong++; 
                        visited[i][j] = true; 
                        q.add(new int[] {i, j}); 
                        
                        while(!q.isEmpty()){
                            int[] cur = q.poll(); 
                            
                            for(int d=0; d<4; d++){
                                int nx = cur[0] + dir[d][0]; 
                                int ny = cur[1] + dir[d][1];
                        
                                if(nx<0 || ny<0 || nx>=n || ny>= m || visited[nx][ny] || grid[nx][ny] == 0) continue; 
                            
                                visited[nx][ny] = true; 
                                q.add(new int[] {nx, ny});
                            }
                        }
                    }
                }
            }
            
            if(dong >= 2) break;
            
            if(dong == 0) {
                time = 0;
                break;
            }
            
            // 녹이기
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    grid[i][j] = Math.max(grid[i][j] - ocean[i][j], 0);
                }
            }
            
            ocean = new int [n][m];
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    int g = grid[i][j];
                    if(g != 0){
                        for(int d=0; d<4; d++){
                            int nx = i + dir[d][0]; 
                            int ny = j + dir[d][1];
                        
                            if(nx<0 || ny<0 || nx>=n || ny>= m) continue; 
                            
                            if(grid[nx][ny] == 0) ocean[i][j]++;
                        }
                    }
                }
            }
            time++;
        }
        System.out.print(time);
    }
}