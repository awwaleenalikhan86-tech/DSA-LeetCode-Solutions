class Solution {
    static void subsequence(int[] nums, List<List<Integer>> ans,
            List<Integer> current, int index) {

        if (index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Include
        int currval = nums[index];
        current.add(currval);
        subsequence(nums, ans, current, index + 1);

        // Backtracking
        current.remove(current.size() - 1);

        // Exclude
        while(index+1 < nums.length && nums[index] == nums[index+1]){
            index++;
        }
        subsequence(nums, ans, current, index + 1);
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        subsequence(nums, ans, current, 0);

        return ans;
    }
}