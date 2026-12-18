import java.util.*;
import java.io.*;

public class Main {

    static int n;
    static int[][] grid;
    static int answer = Integer.MAX_VALUE;
    static boolean[] visited;

    public static void main (String[] args) throws Exception{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        grid = new int [n][n];

        for(int i=0; i<n; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j=0; j<n; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }

//        int limit = 1 << n;
//        int answer = Integer.MAX_VALUE;
//        for(int mask = 0; mask < limit; mask++){
//
//            int a = 0;
//            int b = 0;
//
//            for(int i=0; i< n ; i++){
//
//                int me = mask & (1 << i);
//
//                for(int j=0; j< n; j++){
//
//                    if(i == j) continue;
//
//                    int you = mask & (1 << j);
//
//                    // 같은 팀이다
//                    if(me == you){
//                        if(me == 0){
//                            a += grid[i][j] + grid[j][i];
//                        }
//                        else{
//                            b += grid[i][j] + grid[j][i];
//                        }
//                    }
//                }
//            }
//            answer = Math.min(Math.abs((a / 2) - (b / 2)), answer);
//        }

        visited = new boolean [n];
        dfs(0, 0);

        System.out.println(answer);
    }

    public static void dfs (int depth, int start){

        if(depth == n / 2){

            int diff = cal();
            answer = Math.min (answer, diff);
            return;
        }

        for(int i=start; i<n; i++){

            if(visited[i]) continue;

            visited[i] = true;
            dfs(depth+1, i+1);
            visited[i] = false;
        }
    }

    public static int cal(){

        int a = 0;
        int b = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(i == j) continue;
                if(visited[i] && visited[j]) a += grid[i][j] + grid[j][i];
                else if(!visited[i] && !visited[j]) b += grid[i][j] + grid[j][i];
            }
        }

        a /= 2;
        b /= 2;

        return Math.abs(a -b);
    }
}
