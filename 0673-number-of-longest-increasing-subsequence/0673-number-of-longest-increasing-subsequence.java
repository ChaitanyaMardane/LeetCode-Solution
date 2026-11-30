class Solution {
    public int findNumberOfLIS(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        int[] count = new int[n];
        int best = 1;
        for (int i = 0; i < n; i++) {
            count[i] = 1;
            dp[i] = 1;

            for (int j = 0; j < i; j++) {

                if (arr[i] > arr[j]) {
                    if (dp[j] + 1 > dp[i]) {
                        count[i] = count[j];
                        dp[i] = dp[j] + 1;
                    } else if (dp[j] + 1 == dp[i]) {
                        count[i] += count[j];
                    }
                }
                best = Math.max(best, dp[i]);
            }

        }
        int ans = 0;
        System.out.println(Arrays.toString(count)+"\n"+Arrays.toString(dp));
        for (int i = 0; i < n; i++) {
            if (dp[i] == best) {
                ans += count[i];
            }
        }
        return ans;
    }
}