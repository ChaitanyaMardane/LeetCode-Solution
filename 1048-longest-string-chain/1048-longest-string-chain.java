
class Solution {

    public int longestStrChain(String[] words) {
        int n = words.length; 
        HashMap<String,Integer> map  = new HashMap<>();
        int[] dp = new int[n];

        for( int i = 0 ; i< n ; i++){
            map.put(words[i], i);
            dp[i]=-1;
        }   

        int ans = 0;
        for( int i = 0 ; i< n ; i++){
            ans = Math.max(ans , dfs(i,words,map,dp));
        }
        return ans;
    }
    public int dfs(int i , String[] words , HashMap<String,Integer> map , int[] dp){
        if(i>=words.length) return 0;
        if(dp[i]!=-1) return dp[i];
        String word = words[i];
        int max =1;
        for(int  k = 0 ; k< word.length(); k++){
            String prev = word.substring(0,k)+word.substring(k+1);
            if(map.containsKey(prev)){
                int j = map.get(prev);
                max=Math.max(max, 1 + dfs(j,words,map,dp));
            }
        }
        return dp[i]=max;
    }
}
