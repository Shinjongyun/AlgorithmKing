import java.util.*;
import java.io.*;

public class Main {

    static int n;
    static int[][] grid;
    static int answer = 0;
    static boolean[] visited;
    static int[] arr;

    public static void main (String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        arr = new int [n];
        dfs(0);

        System.out.println(answer);
    }

    static void dfs(int depth){

        if(depth == n) {
            answer++;
            return;
        }

        for(int i=0; i<n; i++){
            if(!canPlace(depth, i)) continue;
            arr[depth] = i;
            dfs(depth + 1);
        }
    }

    static boolean canPlace(int depth, int me){

        for(int i=depth-1; i>=0; i--){
            if(arr[i] == me) return false;
        }

        for(int i=depth-1; i>=0; i--){
            if(Math.abs(i - depth) == Math.abs(me - arr[i])) return false;
        }

        return true;
    }
}
