class Solution {
    static void solve(String digits, String[] mapping, List<String> ans,     StringBuilder current, int index ){
        if(index >= digits.length()){
            ans.add(current.toString());
            return;
        }

        int value = digits.charAt(index) - '0';
        String mapString = mapping[value];
        for(int i=0; i < mapString.length(); i++){
            current.append(mapString.charAt(i));
            solve(digits,mapping,ans,current,index+1);

            // BackTracking using undo

            current.deleteCharAt(current.length()-1);
            
        }
    }
    public List<String> letterCombinations(String digits) {
        String [] mapping = {" ", " ", "abc","def","ghi", "jkl","mno","pqrs",    
                             "tuv", "wxyz"};
        List<String> ans = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        int index = 0;
        solve(digits,mapping,ans,current,index);
        return ans;
    }
}