
class Solution {
    public int[] maxSubsequence(int[] nums, int k) {

        int n = nums.length;

        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Sort indices according to nums values (descending)
        Arrays.sort(indices, (a, b) -> nums[b] - nums[a]);

        // Select k largest elements
        int[] selected = new int[k];

        for (int i = 0; i < k; i++) {
            selected[i] = indices[i];
        }

        // Restore original order
        Arrays.sort(selected);

        // Build answer
        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            ans[i] = nums[selected[i]];
        }

        return ans;
    }
}
