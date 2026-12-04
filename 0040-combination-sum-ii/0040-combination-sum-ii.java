class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        List<List<Integer>> ans = new ArrayList<>();

        helper(0, candidates, target, ans, new ArrayList<>());

        return ans;
    }

    public void helper(int id, int[] arr, int target,
                       List<List<Integer>> ans, List<Integer> ls) {

        if (target == 0) {
            ans.add(new ArrayList<>(ls));
            return;
        }

        for (int i = id; i < arr.length; i++) {

            // Skip duplicates at the same recursion level
            if (i > id && arr[i] == arr[i - 1]) {
                continue;
            }

            if (arr[i] > target) break;

            ls.add(arr[i]);

            helper(i + 1, arr, target - arr[i], ans, ls);

            ls.remove(ls.size() - 1);
        }
    }
}