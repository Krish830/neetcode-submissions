class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(nums, 0, target, new ArrayList<>(), ans);
        return ans;
    }

    private void backtrack(int[] nums, int i, int target, List<Integer> combin, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(combin));
            return;
        }

        if (i == nums.length || target < 0) {
            return;
        }

        // Include nums[i] (can reuse nums[i], so keep index i)
        combin.add(nums[i]);
        backtrack(nums, i, target - nums[i], combin, ans);

        // Backtrack and exclude nums[i] (move to i + 1)
        combin.remove(combin.size() - 1);
        backtrack(nums, i + 1, target, combin, ans);
    }
}