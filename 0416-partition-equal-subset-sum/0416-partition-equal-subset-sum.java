class Solution {
    static boolean solve(int[] nums, int target, int index, int[][] dp){
        if(target == 0){
            return true;
        }
        if(target < 0 || index >= nums.length){
            return false;
        }
        if(dp[index][target] != -1){
            return dp[index][target] == 1;
        }

        //include
        boolean include = solve(nums, target - nums[index] , index+1, dp);
        boolean exclude = solve(nums, target , index+1, dp);

        dp[index][target] = (include || exclude) ? 1:0;

        return include || exclude;
    }
    public boolean canPartition(int[] nums) {
        int sum = 0;

        for(int num : nums){
            sum += num;        
        }
        if(sum%2 != 0){
            return false;
        }

        int target = sum/2;

        int[][]dp = new int [nums.length][target+1];
        for(int[] row : dp){
            Arrays.fill(row , -1);
        }
        return solve(nums, target, 0,dp);
        // return ans;
    }
}