class Solution {
    
    static boolean isEmptycell(char[][] board, int[] emptycells){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j] == '.'){
                    emptycells[0] = i;
                    emptycells[1] = j;
                    return true;
                }
            }
        }
        return false;
    }
    static boolean isSafe(int r ,int c, char charvalue, char[][] board){
       for(int col = 0; col<9; col++){
        if(board[r][col] == charvalue){
            return false;
        }
       }
       for(int row = 0; row<9; row++){
        if(board[row][c] == charvalue){
            return false;
        }
       }

       int row = r - r%3;
       int col = c - c%3;

       for(int i=0; i<3; i++){
        for(int j=0; j<3; j++){
            int actualR = row + i;
            int actualC = col + j;
            if(board[actualR][actualC]==charvalue){
                return false;
            }
        }
       }
       return true;

    }
    static boolean  Sudokusolver(char[][]board){
        int [] emptycells = new int [2];
        if(!isEmptycell(board, emptycells)){
            return true;
        }

        int r = emptycells[0];
        int c = emptycells[1];
        for(int v = 1; v<=9; v++){
            char charvalue = (char)(v +'0');
            if(isSafe(r , c,charvalue, board)){
                board[r][c] = charvalue;

                // recursion call
                if(Sudokusolver(board) == true){
                    return true;
                }

                board[r][c] = '.';
            }
        }
        return false;


    }
    public void solveSudoku(char[][] board) {
        Sudokusolver(board);
    }
}