class Solution {
    static void solve(int[] candidates, int target, List<List<Integer>> ans,
            List<Integer> current, int index, int count, int k) {
        
        if (count == k && target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }
        if (target < 0 || index >= candidates.length) {
            return;
        }
        current.add(candidates[index]);
        //include
        solve(candidates, target - candidates[index], ans, current, index + 1, count+1,k);

        current.remove(current.size() - 1);
        //exculde for no duplicates
        while (index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
            index++;
        }
        solve(candidates, target, ans, current, index + 1,count,k);
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        // Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        // List<Integer> current = new ArrayList<>();
        int [] candidates = {1,2,3,4,5,6,7,8,9};
        int target = n;
        int count = 0;
        solve(candidates, target, ans, new ArrayList<>(), 0 , 0, k);
        return ans;
    }
}