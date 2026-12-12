class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] dist = new int[n + 1];
        

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[n + 1];

        for (int[] edge : relations) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        Queue<int[]> q = new ArrayDeque<>();
        for (int i = 1; i <=n; i++) {
            int x = indegree[i];
            if (x == 0) {
                dist[i] = time[i-1];
                q.offer(new int[] { i, dist[i] });
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int u = curr[0];
     
            for (int v : adj.get(u)) {
                 if (dist[v] < time[v-1] + dist[u]) {
                        dist[v] = time[v-1] + dist[u];
                    }
                indegree[v]--;
                if (indegree[v] == 0) {
                   
                    q.offer(new int[] { v, dist[v] });
                }
            }
        }

        int ans = 0;
        for (int x : dist) {
            ans = Math.max(ans,x);
        }
        return ans;

    }
}