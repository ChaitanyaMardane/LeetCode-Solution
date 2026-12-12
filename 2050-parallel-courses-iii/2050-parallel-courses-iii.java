class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] dist = new int[n + 1];
        

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[n + 1];

        for(int[] edge: relations){
            int  u = edge[0];
            int  v = edge[1];

            adj.get(u).add(v);
            indegree[v]++;
        }
        Queue<Integer> q = new ArrayDeque<>();
        for( int i = 1; i<= n ; i++){
                int x  = indegree[i];
                if(x==0){
                    dist[i]=time[i-1];
                    q.offer(i);
                }
        }

        while(!q.isEmpty()){
            int u = q.poll();
            for( int v : adj.get(u)){
                if(dist[v]< dist[u]+time[v-1]){
                    dist[v]=dist[u]+time[v-1];
                }
                indegree[v]--;
                if(indegree[v]==0){
                    q.offer(v);
                }
            }
        }

        int max = 0;
        for( int x : dist){
            max=Math.max(max,x);
        }
        return max;
    }
}