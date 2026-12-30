class Solution {
    static boolean isSafe(int row, int col, int n, char[][]board){
        //upper diagonal
        int r = row-1;
        int c = col-1;

        while(r >= 0 && c >= 0){
            if(board[r][c] == 'Q'){
                return false;
            }
            r--;
            c--;
        }

        //left horizontal
        r = row;
        c = col-1;

        while(c >= 0){
            if(board[r][c] == 'Q'){
                return false;
            }
            // r--;
            c--;
        }

        //lower diagonal
        r = row+1;
        c = col-1;

        while(r < n && c >= 0){
            if(board[r][c] == 'Q'){
                return false;
            }
            r++;
            c--;
        }
        return true;
    }
    static void solve(int n, char[][] board,List<List<String>> ans,int col){
        if(col >= n){
           List<String> temp = new ArrayList<>();
           for(int i=0; i<n; i++){
            temp.add(new String(board[i]));
           }
           ans.add(temp);
           return;
        }

        for(int row=0; row<n; row++){
           if(isSafe(row,col,n,board)){
            board[row][col] = 'Q';
            solve(n,board,ans,col+1);

            board[row][col] = '.';
           }

        }
    }
    public List<List<String>> solveNQueens(int n) {
        char [][] board = new char[n][n];
        for(int i=0; i<n; i++){
            Arrays.fill(board[i], '.');
        }
        List<List<String>> ans = new ArrayList<>();
        int col = 0;
        solve(n,board,ans,col);
        return ans;
    }
}