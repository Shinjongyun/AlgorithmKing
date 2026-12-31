import java.util.*; 
import java.io.*;

class Main{
    
    static Deque<Integer> q;
    static int T;
    
    public static void main (String[] args) throws Exception{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for(int t =0; t<T; t++){
            q =  new ArrayDeque<>();
            
            String command = br.readLine(); 
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int [n]; 
            String um = br.readLine(); 
            String um1 = um.substring(1); 
            String um2 = um1.substring(0, um1.length()-1);
            String[] s = um2.split(",");
            
            for(int i=0; i<n; i++){
                arr[i] = Integer.parseInt(s[i]);
                q.addLast(arr[i]);
            }
            
            boolean flag = false;
            boolean reverse = false;
            for(int i=0; i<command.length(); i++){
                
                if(command.charAt(i) == 'D'){
                    if(q.isEmpty()){
                        // error
                        flag = true;
                        break;
                    }
                    if(reverse) q.pollLast(); 
                    else q.pollFirst();
                }
                else{
                    if(reverse) reverse = false; 
                    else reverse = true;
                }
            }
            
            if(flag){
                sb.append("error").append("\n");
            }
            else{
                sb.append("[");
                while(!q.isEmpty()){
                    int cur;
                    if(reverse) cur = q.pollLast();
                    else cur = q.pollFirst();

                    sb.append(cur);
                    if(!q.isEmpty()) sb.append(",");
                }
                sb.append("]").append("\n");
            }
        } 
        System.out.print(sb.toString());
    }
}