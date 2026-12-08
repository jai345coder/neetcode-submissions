class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return dp(0, nums, dp);
    }

    private int dp(int i, int[] nums, int[] memo) {
        if (i >= nums.length) {
            return 0;
        }

        if (memo[i] != -1) {
            return memo[i];
        }

        int robCurrent = nums[i] + dp(i + 2, nums, memo);
        int skipCurrent = dp(i + 1, nums, memo);

        memo[i] = Math.max(robCurrent, skipCurrent);
        return memo[i];
    }
}
