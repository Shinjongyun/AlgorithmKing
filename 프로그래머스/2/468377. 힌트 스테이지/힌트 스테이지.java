import java.util.*;

class Solution {
    
    static int n, answer = Integer.MAX_VALUE;
    
    public int solution(int[][] cost, int[][] hint) {
        
        n = cost.length;
        int limit = 1 << (n - 1);
        
        for(int mask = 0; mask < limit; mask++){
            
            int total = 0;
            int[] ticket = new int [n];
            for(int i=0; i<n; i++){
                
                int cur = Math.min(ticket[i], n - 1);
                total += cost[i][cur];
                
                if(i==n-1) break;
                
                if((mask & (1 << i)) != 0){
                    
                    total += hint[i][0];
                    for(int j=1; j<hint[i].length; j++){
                        
                        int curHint = hint[i][j] - 1;
                        
                        ticket[curHint]++;
                    }
                }
                
            }
            answer = Math.min(answer, total);
        }
        
        return answer;
    }
}