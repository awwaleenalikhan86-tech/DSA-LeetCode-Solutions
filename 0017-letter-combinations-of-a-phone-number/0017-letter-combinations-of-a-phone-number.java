class Solution {
    static void solve( String digits, List<String> ans , StringBuilder current, String[]mapping , int index){
        if(index >= digits.length()){
            ans.add(current.toString());
            return;
        }

        int value = digits.charAt(index) - '0';
        String mapstr = mapping[value];
        for(int i=0; i<=mapstr.length()-1; i++){
            current.append(mapstr.charAt(i));
            solve(digits, ans, current, mapping, index+1);

            // backtraking
            current.deleteCharAt(current.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        StringBuilder current = new  StringBuilder();
        String[] mapping = {" ", " ","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        solve(digits, ans, current, mapping, 0);
        return ans;
    }
}