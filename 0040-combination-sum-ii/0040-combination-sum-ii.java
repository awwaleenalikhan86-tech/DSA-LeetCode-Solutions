class Solution {
    static void solve(int[]candidates, int target, List<List<Integer>> ans,
                    List<Integer> current ,int index){
        if(target == 0){
            ans.add(new ArrayList<>(current));
            return;
        }
        if(target < 0 || index >= candidates.length){
            return;
        }
        current.add(candidates[index]);
        //include
        solve(candidates , target-candidates[index], ans , current , index+1);

        current.remove(current.size()-1);
        //exculde for no duplicates
        while(index+1 < candidates.length && candidates[index] == candidates[index+1]){
            index++;
        }
        solve(candidates , target , ans , current , index+1);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        // List<Integer> current = new ArrayList<>();
        solve(candidates, target, ans, new ArrayList<>(), 0);
        return ans;
    }
}