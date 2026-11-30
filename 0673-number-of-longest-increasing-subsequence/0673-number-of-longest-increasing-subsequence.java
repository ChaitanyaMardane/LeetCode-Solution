class Solution {
    public int findNumberOfLIS(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        int[] count = new int[n];
        int best =0;
        for(int i =0;i<n;i++){
            dp[i]=1;
            count[i]=1;
            
            for(int j =0;j<i; j++){
                
                if(arr[j]<arr[i] && dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                    count[i]=count[j];
                }
                else if(arr[j]<arr[i] &&  dp[j]+1==dp[i]){
                    count[i]+=count[j];
                }
            }
            best = Math.max(best,dp[i]);
        }
     System.out.println(Arrays.toString(count)+"\n"+Arrays.toString(dp));
        int res =0;
        for(int i =0; i < n ; i++){
            if(dp[i]==best)res += count[i];
        }
        // if(res==1 )return arr.length;
     return res;
        
    }
     public int[] lis(int[] arr){
        int n = arr.length;
        int[] dp = new int[n+1];
        int best =0;
        for(int i =0;i<n;i++){
            dp[i]=1;
            
            for(int j =0;j<i; j++){
                if(arr[j]<arr[i] && dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                }
            }
            best = Math.max(best,dp[i]);
        }
        dp[n]=best;
        return dp;
    }
}