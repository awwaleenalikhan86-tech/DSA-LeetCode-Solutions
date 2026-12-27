class Solution {
    static void solve(int[] candidates, int target, List<List<Integer>> ans, List<Integer> current, int index){

        //Base condition
        if(target == 0){
            ans.add(new ArrayList<>(current));
            return;
        }

        if(index >= candidates.length || target < 0){
            return;
        }

        int currval = candidates[index];
        //preprocessing
        current.add(currval);
        //include
        solve(candidates, target-candidates[index], ans , current, index);

        //preprocessing
        current.remove(current.size()-1);
        //exclude
        solve(candidates, target, ans, current, index+1);

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        solve(candidates, target, ans , current, 0);
        return ans;
    }
}