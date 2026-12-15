class Solution {
    static int solve(int [] coins, int amount, int index, int[][] dp ){
        if(amount == 0){
            return 0;
        }
        if(amount < 0  || index >= coins.length){
            return 1000000;
        }

        if(dp[index][amount] != -1){
            return dp[index][amount];
        }

        int include = 1000000;
        if(coins[index] <= amount){
            include = 1 + solve(coins, amount - coins[index] , index, dp);
        }

        int exclude = solve(coins,amount,index+1,dp);

        return dp[index][amount] = Math.min(include, exclude);
        
    }
    public int coinChange(int[] coins, int amount) {
        // int ans =solve(coins, amount);
        int [][] dp = new int[coins.length][amount+1];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        int ans = solve(coins, amount , 0 , dp);
        return ans >= 1000000 ? -1 : ans;
    }
}