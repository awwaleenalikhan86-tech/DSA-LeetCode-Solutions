class Solution {
    // static int solve(int[] nums, int index){
    //     if(index >= nums.length){
    //         return 0;
    //     }

    //     int include = nums[index] + solve(nums, index+2);
    //     int exclude = 0 + solve(nums, index+1);
    //     int finalans = Math.max(include, exclude);
    //     return finalans;
    // }
    public int rob(int[] nums) {
        // int index = 0;
        // int ans = solve(nums, index);
        // return ans;

        int prev1 = 0;
        int prev2 = 0;

        for(int num : nums){
            int curr = Math.max(prev1,prev2 + num);
            prev2 = prev1;
            prev1 = curr;

        }
        return prev1;

    }
}