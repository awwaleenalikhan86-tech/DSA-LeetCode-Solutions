
import java.util.Arrays;

class Solution {

    static int solve(int[][] mat, int target, int row, int sum, int[][] dp) {

        if (row >= mat.length) {
            return Math.abs(target - sum);
        }

        if (dp[row][sum] != -1) {
            return dp[row][sum];
        }

        int mini = Integer.MAX_VALUE;

        for (int num : mat[row]) {
            int ans = solve(mat, target, row + 1, sum + num, dp);
            mini = Math.min(mini, ans);
        }

        return dp[row][sum] = mini;
    }

    public int minimizeTheDifference(int[][] mat, int target) {

        int maxsum = 0;

        for (int[] row : mat) {
            int maxi = 0;

            for (int val : row) {
                maxi = Math.max(maxi, val);
            }

            maxsum += maxi;
        }

        int[][] dp = new int[mat.length][maxsum + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(mat, target, 0, 0, dp);
    }
}
