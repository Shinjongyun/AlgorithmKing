import java.util.*;

class Solution {
    
    static int[] answer = new int [4];
    static List<Edge>[] graph;
    static int n;
    static int start;
    
    class Edge{
        int to;
        boolean visited;
        
        Edge(int t){
            this.to = t;
            visited = false;
        }
    }
    
    public int[] solution(int[][] edges) {
        
        for(int i=0; i<edges.length; i++){
            for(int j=0; j<edges[i].length; j++){
                int from = edges[i][0]; 
                int to = edges[i][1]; 
                n = Math.max(n, to); 
                n = Math.max(n, from);
            }
        }
        
        
        graph = new List[n+1]; for(int i=1; i<=n; i++) graph[i] = new ArrayList<>(); 
        
        int[] indegree = new int [n+1];
        for(int [] e : edges){
            int from = e[0];
            int to = e[1]; 
            graph[from].add(new Edge(to)); 
            indegree[to]++;
            indegree[from]--;
        }
        
        for(int i=1; i<=n; i++){
            if(indegree[i] < 0 && graph[i].size() >= 2){
                start = i; 
                answer[0] = start; 
                break; 
            }
        }
        
        for(Edge e : graph[start]){
            e.visited = true;
            bfs(e);
        }
        
        return answer;
    }
    
    public static void bfs(Edge first){
        
        Queue<Edge> q = new LinkedList<>();
        q.add(first);
        
        boolean isPal = false;
        boolean isMak = false;
        
        while(!q.isEmpty()){
            
            Edge edge = q.poll();
            int cur = edge.to;
            
            if(graph[cur].size() == 0) isMak = true;
            
            for(Edge e : graph[cur]){
                
                if(graph[cur].size() >= 2) isPal = true; 
                
                if(e.visited) continue;
                e.visited = true;
                q.add(e);
            }
        }
        
        if(isPal) answer[3]++;
        else if(isMak) answer[2]++;
        else answer[1]++;
        
    }
}