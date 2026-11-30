
class Solution {

    public int longestStrChain(String[] words) {

        int n = words.length;
        

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(words[i], i);
        }

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, dfs(i, words, map, dp));
        }

        return ans;
    }

    public int dfs(int i, String[] words,
                   HashMap<String, Integer> map, int[] dp) {

        // Memoization check
        if (dp[i] != -1) return dp[i];

        // Current word itself forms a chain of length 1
        int max = 1;

        String word = words[i];

        // Generate all possible predecessors
        for (int k = 0; k < word.length(); k++) {

            String prev = word.substring(0, k)
                        + word.substring(k + 1);

            // Check whether predecessor exists
            if (map.containsKey(prev)) {

                int j = map.get(prev);

                max = Math.max(max, 1 + dfs(j, words, map, dp));
            }
        }

        return dp[i] = max;
    }
}
