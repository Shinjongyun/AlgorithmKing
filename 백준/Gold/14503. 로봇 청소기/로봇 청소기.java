import java.util.*; 
import java.io.*; 

class Main{
    
    static int n, m;
    static int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    static int[][] grid;
    static int answer = 0;
    
    public static void main (String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine()); 
        n = Integer.parseInt(st.nextToken()); 
        m = Integer.parseInt(st.nextToken()); 
        grid = new int [n][m];
        
        st = new StringTokenizer(br.readLine()); 
        int r = Integer.parseInt(st.nextToken()); 
        int c = Integer.parseInt(st.nextToken()); 
        int cd1 = Integer.parseInt(st.nextToken()); 
        
        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine()); 
            for(int j=0; j<m; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        Queue<int []> q = new LinkedList<>(); 
        q.add(new int[] {r, c, cd1});
        
        while(!q.isEmpty()){
            
            int[] cur = q.poll(); 
            int x = cur[0];
            int y = cur[1];
            int cd = cur[2]; 
            
            // 1번
            if(grid[x][y] == 0){
                answer++;
                grid[x][y] = 2;
            }
            
            // 2번
            boolean flag = false; 
            for(int d=0; d<4; d++){
                int nx = x + dir[d][0];
                int ny = y + dir[d][1]; 
                if(nx <0 || ny<0 || nx>= n || ny>=m) continue; 
                if(grid[nx][ny] == 0) flag = true; 
            }
            // 청소 되지 않은 칸이 없다
            if(!flag){
                int nd = (cd + 2) % 4; 
                int nx = x + dir[nd][0];
                int ny = y + dir[nd][1]; 
                // 후진 불가능
                if(nx <0 || ny<0 || nx>= n || ny>=m || grid[nx][ny] == 1) break; 
                q.add(new int[] {nx, ny, cd});
                continue; 
            }
            
            // 3번
            flag = false; 
            for(int d=0; d<4; d++){
                int nx = x + dir[d][0];
                int ny = y + dir[d][1]; 
                if(nx <0 || ny<0 || nx>= n || ny>=m || grid[nx][ny] == 1 || grid[nx][ny] == 2) continue; 
                flag = true; 
            }
            // 청소되지 않은 칸이 있는 경우,
            if(flag){
                int nd = 2; 
                if(cd == 0) nd = 3;
                if(cd == 1) nd = 0;
                if(cd == 2) nd = 1;

                int nx = x + dir[nd][0];
                int ny = y + dir[nd][1]; 
                if(nx <0 || ny<0 || nx>= n || ny>=m || grid[nx][ny] == 1 || grid[nx][ny] == 2) {
                    q.add(new int[] {x, y, nd});
                    continue;
                }
                q.add(new int[] {nx, ny, nd});
            }
        }
        
        System.out.print(answer);
    }
}
        