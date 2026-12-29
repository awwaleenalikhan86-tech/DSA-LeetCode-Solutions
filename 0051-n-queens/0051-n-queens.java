class Solution {

    static boolean isSafeMove(int rowIndex, int colIndex, int n, char[][] board) {

        int row = rowIndex;
        int col = colIndex - 1;

        // left horizontal
        while (col >= 0) {
            if (board[row][col] == 'Q') {
                return false;
            }
            col--;
        }

        // left upper diagonal
        row = rowIndex - 1;
        col = colIndex - 1;

        while (row >= 0 && col >= 0) {
            if (board[row][col] == 'Q') {
                return false;
            }

            row--;
            col--;
        }

        // left lower diagonal
        row = rowIndex + 1;
        col = colIndex - 1;

        while (row < n && col >= 0) {
            if (board[row][col] == 'Q') {
                return false;
            }

            row++;
            col--;
        }

        return true;
    }

    static void solve(int n, char[][] board, int colIndex, List<List<String>> ans) {

        if (colIndex >= n) {

            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        for (int row = 0; row < n; row++) {

            if (isSafeMove(row, colIndex, n, board)) {

                board[row][colIndex] = 'Q';

                solve(n, board, colIndex + 1, ans);

                // Backtracking
                board[row][colIndex] = '.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        List<List<String>> ans = new ArrayList<>();

        solve(n, board, 0, ans);

        return ans;
    }
}