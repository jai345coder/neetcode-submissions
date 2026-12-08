class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n];
        Arrays.fill(dp , -1);

        return  Math.min(DP(0 , cost , dp) , DP(1 , cost , dp));
        
       
    }


    private int DP(int i , int nums[] , int dp[] ){
        if(i >= nums.length){
            return 0;
        }

        if(dp[i] != -1) return dp[i];

        int c1 = DP(i+1 , nums , dp );
        int c2 = DP(i+2 , nums , dp );

        return dp[i] =nums[i] +  Math.min(c1 , c2);

    }
}
