class Solution {
    // static void getAllSubsequences(int[] nums , int index, List<Integer> current,List<List<Integer>> ans){
    //     // base case
    //     if(index == nums.length){
    //         ans.add(new  ArrayList<>(current));
    //         return;
    //     }

    //     //processing 
    //     //include
    //     current.add(nums[index]);
    //     getAllSubsequences(nums, index + 1, current, ans);

    //     //exclude
    //     current.remove(current.size() - 1);
    //     getAllSubsequences(nums, index + 1, current, ans);

    // }
    // static void subsequence(int[] nums, List<List<Integer>> ans,
    //         List<Integer> current, int index) {

    //     if (index == nums.length) {
    //         ans.add(new ArrayList<>(current));
    //         return;
    //     }

    //     // Include
    //     int currval = nums[index];
    //     current.add(currval);
    //     subsequence(nums, ans, current, index + 1);

    //     // Backtracking
    //     current.remove(current.size() - 1);

    //     // Exclude
    //     subsequence(nums, ans, current, index + 1);
    // }

    static void solve(int[]nums , List<List<Integer>> ans , List<Integer> current, int index){
        if(index == nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        int currval = nums[index];

        current.add(currval);
        solve(nums, ans,current, index+1);

        current.remove(current.size()-1);
        while(index+1 < nums.length && nums[index] == nums[index+1]){
            index++;
        }
        solve(nums, ans, current, index+1);
    }
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        // subsequence(nums, ans, current, 0);
        solve(nums, ans, current, 0);

        return ans;

    }
}