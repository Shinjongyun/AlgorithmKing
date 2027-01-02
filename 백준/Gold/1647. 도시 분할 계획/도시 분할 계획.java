import java.util.*;
import java.io.*;

class Main {

    static int n, m;
    static List<int[]>[] graph;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        graph = new ArrayList[n];

        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());

            int from = Integer.parseInt(st.nextToken()) - 1;
            int to = Integer.parseInt(st.nextToken()) - 1;
            int weight = Integer.parseInt(st.nextToken());

            graph[from].add(new int[]{to, weight});
            graph[to].add(new int[]{from, weight});
        }

        int cnt = 0;
        int max = 0;
        int mst = 0;

        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        boolean[] visited = new boolean[n];

        q.add(new int[]{0, 0});

        while(!q.isEmpty()){

            int[] c = q.poll();
            int cur = c[0];
            int w = c[1];

            if(visited[cur]) continue;

            max = Math.max(max, w);
            visited[cur] = true;
            mst += w;

            if(++cnt == n) break;

            for(int[] next : graph[cur]){
                if(!visited[next[0]]){
                    q.add(next);
                }
            }
        }

        System.out.print(mst - max);
    }
}