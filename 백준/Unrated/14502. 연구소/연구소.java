import java.util.*; 
import java.io.*; 

class Main{
    
    static int[][] grid;
    static int n, m;
    static int[][] dir = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};
    static int answer = 0;
    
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
            }
        }
        
        dfs(0);
        
        System.out.println(answer);
    }
    
    public static void dfs (int depth){
        
        if(depth == 3){
            cal();
            return;
        }
        
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1 || grid[i][j] == 2) continue; 
                grid[i][j] = 1; 
                dfs(depth + 1); 
                grid[i][j] = 0;
            }
        }
    }
    
    public static void cal(){
        
        int[][] grids = new int[n][m] ;
        
        Queue<int []> q = new LinkedList<>();
        for(int i=0; i<n; i++){
            for(int j =0; j<m; j++){
                grids[i][j] = grid[i][j]; 
                if(grid[i][j] == 2) q.add(new int[] {i, j});
            }
        }
        
        while(!q.isEmpty()){
            
            int[] cur = q.poll(); 
            
            for(int i=0; i<4; i++){
                int nx = cur[0] + dir[i][0]; 
                int ny = cur[1] + dir[i][1]; 
                
                if(nx < 0 || ny < 0 || nx >= n || ny >= m || grids[nx][ny] == 1 || grids[nx][ny] == 2) continue; 
                grids[nx][ny] = 2; 
                q.add(new int[] {nx, ny});
            }
        }
        
        int num = 0; 
        for(int i=0; i<n; i++){
            for(int j =0; j<m; j++){
                if(grids[i][j] == 0) num++;
            }
        }
        answer = Math.max(answer, num);
    }
}
