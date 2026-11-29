class Solution {
    public int lengthOfLIS(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        int best =0;
        for(int i = 0 ; i < n ; i++){
            dp[i]=1;
            int curr = arr[i];
            for(int j= 0; j<i; j++){
                if(curr>arr[j])    dp[i]=Math.max(dp[i],dp[j]+1);
            }
            best = Math.max(best, dp[i]);
        }
        return best;



        // int[][] dp = new int[n+1][n+1];
        // for(int index= n-1; index >=0;index--){
        //     for( int  prev = n-1; prev>=-1; prev--){
        //         int pick= 0;
        //         if(prev==-1 || arr[index]> arr[prev]){
        //             pick= 1+ dp[index+1][index+1];
        //         }
        //         int notPick = dp[index+1][prev+1];
        //         dp[index][prev+1] = Math.max(pick,notPick);
        //     }
        // }
        // return dp[0][0];
    
    }

    public static int printSubseq(int n, int prev, int[] arr,int[][] dp) {
        if (n == arr.length)
            return 0;

        if(dp[n][prev+1]!=-1) return dp[n][prev+1];
        int pick = 0;
        if (prev == -1 || arr[n] > arr[prev]) {
            pick = 1 + printSubseq(n + 1, n, arr,dp);
        }
        return dp[n][prev+1]=Math.max(pick, printSubseq(n + 1, prev, arr,dp));

    }
}