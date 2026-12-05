class Solution {
    public int minimumObstacles(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[] dr = {0 ,0,1,-1};
        int[] dc = {1,-1,0 ,0};

        ArrayDeque<int[]> q = new ArrayDeque<>();
        boolean vis[][] = new boolean[n][m];
        q.offer(new int[]{0,0,0});
        vis[0][0]=true;

        while(!q.isEmpty()){
            int[] curr = q.pollFirst();
            int r = curr[0];
            int c = curr[1];
            int obs = curr[2];

            if( r==n-1 && c==m-1) return obs;

            for(int i = 0 ; i < 4 ; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr>=0 && nr < n && nc  >= 0  && nc < m ){
                    
                    if(!vis[nr][nc]){
                        vis[nr][nc]=true;
                        if(grid[nr][nc]==0){
                            q.offerFirst(new int[]{nr,nc,obs});
                        }
                        else{
                            q.offerLast(new int[]{nr,nc,obs+1});

                        }
                    }

                }

            }
        }
        return -1;
    }
}