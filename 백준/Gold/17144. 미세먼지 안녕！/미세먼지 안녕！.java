import java.util.*; 
import java.io.*;

class Main{
    
    static int n, m, T;
    static int[][] grid;
    static int[] air1;
    static int[] air2;
    static int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    
    public static void main (String[] args) throws Exception{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()); 
        
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        T = Integer.parseInt(st.nextToken());
        grid = new int [n][m]; 
        air1 = new int[2];
        air2 = new int[2];
        
        boolean flag = false;
        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<m; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
                int g = grid[i][j]; 
                    if(g == -1){
                        if(!flag){
                            air1[0] = i;
                            air1[1] = j; 
                            flag = true; 
                        }
                        else {
                            air2[0] = i;
                            air2[1] = j; 
                        }
                    }
            }
        }
        
        for(int t=0; t<T; t++){
            
            // 확산
            int[][] degree = new int[n][m]; 
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    if(grid[i][j] == 0 && grid[i][j] == -1) continue; 
                    
                    for(int d=0; d<4; d++){
                        int nx = i + dir[d][0];
                        int ny = j + dir[d][1]; 
                        
                        if(nx<0 || ny<0 || nx>=n || ny>=m || grid[nx][ny] == -1) continue; 
                        
                        int um = grid[i][j] / 5;
                        degree[nx][ny] += um; 
                        degree[i][j] -= um;
                    }
                }
            }
            
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    if(degree[i][j] == 0 || grid[i][j] == -1) continue; 
                    
                    grid[i][j] += degree[i][j];
                }
            }
            
            int[][] grid1 = new int[n][m];
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    grid1[i][j] = grid[i][j];
                }
            }
            
            // 순환
            int[][] si = {{0, 1}, {-1, 0}, {0, -1}, {1, 0}}; 
            Queue<int []> q = new LinkedList<>(); 
            q.add(new int[] {air1[0], air1[1] + 1, 0}); 
            
            int d = 0;
            while(!q.isEmpty()){
                int[] cur = q.poll(); 
                
                if(cur[0] == air1[0] && cur[1] == air1[1]) break;
                
                grid[cur[0]][cur[1]] = cur[2];
                
                int nx = cur[0] + si[d][0];
                int ny = cur[1] + si[d][1];
                
                if(nx<0 || ny<0 || nx>=n || ny >=m){
                    d++;
                    nx = cur[0] + si[d][0];
                    ny = cur[1] + si[d][1];
                }
                q.add(new int[] {nx, ny, grid1[cur[0]][cur[1]]});
            }
            
            int[][] bansi = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; 
            q = new LinkedList<>(); 
            q.add(new int[] {air2[0], air2[1] + 1, 0}); 
            
            d = 0;
            while(!q.isEmpty()){
                int[] cur = q.poll(); 
                
                if(cur[0] == air2[0] && cur[1] == air2[1]) break;
                
                grid[cur[0]][cur[1]] = cur[2];
                
                int nx = cur[0] + bansi[d][0];
                int ny = cur[1] + bansi[d][1];
                
                if(nx<0 || ny<0 || nx>=n || ny >=m){
                    d++;
                    nx = cur[0] + bansi[d][0];
                    ny = cur[1] + bansi[d][1];
                }
                q.add(new int[] {nx, ny, grid1[cur[0]][cur[1]]});
            }
        }
        
        int answer = 0; 
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] != 0 && grid[i][j] != -1) answer += grid[i][j]; 
            }
        }
        System.out.print(answer);
    }
}