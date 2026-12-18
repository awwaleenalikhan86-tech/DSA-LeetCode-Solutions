class Solution {
   
    static boolean solve(int[] nums, int index, int[] dp) {

        if(index >= nums.length - 1) {
            return true;
        }

        if(dp[index] != -1) {
            return dp[index] == 1;
        }

        if(nums[index] == 0) {
            dp[index] = 0;
            return false;
        }

        int jumpvalue = nums[index];

        for(int i = 1; i <= jumpvalue; i++) {

            boolean recans = solve(nums, index + i, dp);

            if(recans) {
                dp[index] = 1;
                return true;
            }
        }

        dp[index] = 0;
        return false;
    }
    public boolean canJump(int[] nums) {
        int[] dp = new int[nums.length];
        // for(int row : dp){
            Arrays.fill(dp,-1);
        // }
        return solve(nums,0,dp);

        // for(int i=0; i<=nums.length; i++){
        //     int maxsum = 0;
        //     if(i > maxsum){
        //         return false;
        //     }

        //     maxsum = Math.max(maxsum , i + nums[i]);
        //     if(maxsum >= nums.length-1){
        //         return true;
        //     }
        // }
        // return false;
    }
}