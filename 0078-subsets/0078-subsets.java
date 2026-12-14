class Solution {
    static void getAllSubsequences(int[] nums , int index, List<Integer> current,List<List<Integer>> ans){
        // base case
        if(index == nums.length){
            ans.add(new  ArrayList<>(current));
            return;
        }

        //processing 
        //include
        current.add(nums[index]);
        getAllSubsequences(nums, index + 1, current, ans);
        
        //exclude
        current.remove(current.size() - 1);
        getAllSubsequences(nums, index + 1, current, ans);
        

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
     
        int index = 0;
        getAllSubsequences(nums, 0, new ArrayList<>(), ans);
        return ans;

    }
}