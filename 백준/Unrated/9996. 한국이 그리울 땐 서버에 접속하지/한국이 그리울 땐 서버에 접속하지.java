
import java.util.*; 
import java.io.*; 

class Main{
    
    static int n;
    static boolean[] answer;
    
    public static void main (String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        n = Integer.parseInt(br.readLine());
        answer = new boolean [n]; 
        
        String pattern = br.readLine();
        String[] split = pattern.split("\\*");
        
        for(int i=0; i<n; i++){
            String cur = br.readLine(); 
            
            if(cur.length() >= split[0].length() + split[1].length() && cur.startsWith(split[0]) && cur.endsWith(split[1])){
                answer[i] = true;
            }
        }
        
        StringBuilder sb = new StringBuilder(); 
        for(int i=0; i<n; i++){
            if(answer[i]) sb.append("DA");
            else sb.append("NE");
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}