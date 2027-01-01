import java.util.*;
import java.io.*; 

class Main{
    
    static int[][] arr = new int [4][8];
    
    public static void main (String[] args) throws Exception{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        for(int i=0; i<4; i++){
            String line = br.readLine();
            for(int j=0; j<8; j++){
                arr[i][j] = line.charAt(j) - '0';
            }
        }
        
        int T = Integer.parseInt(br.readLine()); 
        for(int t=0; t<T; t++){
            
            StringTokenizer st = new StringTokenizer(br.readLine()); 
            int who = Integer.parseInt(st.nextToken()); 
            int what = Integer.parseInt(st.nextToken()); 
            
            boolean[] turn = new boolean [4];
            if(who == 1){
                    turn[0] = true;
                    for(int i=0; i<3; i++){
                        if(arr[i][2] != arr[i+1][6]){
                            turn[i+1] = true;
                        }else break;
                    }
            }
            else if(who == 2){
                turn[1] = true;
                    for(int i=1; i<3; i++){
                        if(arr[i][2] != arr[i+1][6]){
                            turn[i+1] = true;
                        }else break;
                 }
                if(arr[0][2] != arr[1][6]) turn[0] = true;
            }
            else if(who == 3){
                turn[2] = true;
                if(arr[2][2] != arr[3][6]) turn[3] = true;
                for(int i=2; i>=1; i--){
                    if(arr[i][6] != arr[i-1][2]){
                            turn[i-1] = true;
                     }else break;
                }
            }
            else{
                turn[3] = true;
                for(int i=3; i>=1; i--){
                    if(arr[i][6] != arr[i-1][2]){
                        turn[i-1] = true;
                     }else break;
                }
            }
            
            for(int i =0; i<4; i++){
                
                if(turn[i]){
                     if((who - 1 + i) % 2 == 0){
                         int dir = what;
                         arr[i] = change(arr[i], dir);
                     }   
                    else{
                        int dir; 
                        if(what == -1) dir = 1;
                        else dir = -1;
                        arr[i] = change(arr[i], dir);
                    }
                }
            }
        }
        int answer = 0;
        for(int i=0; i<4; i++){
            if(arr[i][0] == 1) answer += Math.pow(2, i);
        }
        System.out.print(answer);
    }
    
    public static int[] change(int[] um, int dir){
        Deque<Integer> q = new ArrayDeque<>(); 
        int[] newArr = new int[um.length];
        for(int i=0; i<um.length; i++){
                q.addLast(um[i]);
        }
        if(dir == 1){
            int first = q.pollLast();
            int idx = 0; 
            newArr[idx++] = first;
            while(!q.isEmpty()){
                int cur = q.pollFirst();
                newArr[idx++] = cur;
            }
        }
        else{
            int first = q.pollFirst();
            newArr [um.length - 1] = first;
            int idx = 0;
            while(!q.isEmpty()){
                int cur = q.pollFirst();
                newArr[idx++] = cur;
            }
        }
        return newArr;
    }
}