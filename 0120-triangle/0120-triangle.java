class Solution {
    // static int solve(List<List<Integer>> triangle, int rowindex, int colindex, int[][]dp){
    //     if(rowindex == triangle.size()-1){
    //         return triangle.get(rowindex).get(colindex);
    //     }

    //     if(dp[rowindex][colindex] != -1){
    //         return dp[rowindex][colindex];
    //     }


    //     int downAns = solve(triangle, rowindex+1,colindex,dp);
    //     int diagAns = solve(triangle, rowindex+1,colindex+1,dp);
    //     int finalAns = triangle.get(rowindex).get(colindex) + Math.min(downAns,diagAns);
    //     return dp[rowindex][colindex] = finalAns;
    // }
    public int minimumTotal(List<List<Integer>> triangle) {
        // int rowindex = 0;
        // int colindex = 0;
        // int ans = solve(triangle,0, 0);
        // return ans;

        int n = triangle.size();
        int [][] dp = new int[n][n];
        // for(int[] row : dp){
        //     Arrays.fill(row,-1);
        // }
        // return solve(triangle,0,0,dp);

        //base condition
        for(int i=0; i<n; i++){
            dp[n-1][i] = triangle.get(n-1).get(i);
        }


        for(int i=n-2; i>=0; i--){
            for(int j=0; j<=i; j++){
                int down = dp[i+1][j];
                int diagonal = dp[i+1][j+1];
                dp[i][j] = triangle.get(i).get(j) + Math.min(down,diagonal);
            }
        }
        return dp[0][0];
    }
}