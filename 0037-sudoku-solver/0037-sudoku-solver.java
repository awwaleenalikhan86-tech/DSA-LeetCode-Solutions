class Solution {
    static boolean isempty(char[][] board,int[] isempty){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j] == '.'){
                    isempty[0] = i;
                    isempty[1] = j;
                    return true;
                }
            }
        }
        return false;
    }

    static boolean isSafe(char[][] board, int r , int c, char cVal){

        for(int row=0; row<9; row++){
            if(board[row][c] == cVal){
                return false;
            }
        }

        
        for(int col=0; col<9; col++){
            if(board[r][col] == cVal){
                return false;
            }
        }

        // 3*3 check

        int row = r - r%3;
        int col = c - c%3;
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                int actualR = row + i;
                int actualC = col + j;
                if(board[actualR][actualC] == cVal){
                    return false;
                }
            }
        }
        return true;

    }

    static boolean solve(char[][] board){
        int[] isempty = new int[2];
        if(!isempty(board , isempty)){
            return true;
        }

        int r = isempty[0];
        int c = isempty[1];

        for(int v=1; v<=9; v++){
            char cVal = (char)(v+'0');
            if(isSafe(board, r,c ,cVal)){
                board[r][c] = cVal;
                // solve(board);

                if(solve(board) == true){
                    return true;
                }

                board[r][c] = '.';
            }
        }

        return false;

    }
    public void solveSudoku(char[][] board) {
        solve(board);
    }
}







































































































// class Solution {
    
//     static boolean isEmptycell(char[][] board, int[] emptycells){
//         for(int i=0; i<9; i++){
//             for(int j=0; j<9; j++){
//                 if(board[i][j] == '.'){
//                     emptycells[0] = i;
//                     emptycells[1] = j;
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
//     static boolean isSafe(int r ,int c, char charvalue, char[][] board){
//        for(int col = 0; col<9; col++){
//         if(board[r][col] == charvalue){
//             return false;
//         }
//        }
//        for(int row = 0; row<9; row++){
//         if(board[row][c] == charvalue){
//             return false;
//         }
//        }

//        int row = r - r%3;
//        int col = c - c%3;

//        for(int i=0; i<3; i++){
//         for(int j=0; j<3; j++){
//             int actualR = row + i;
//             int actualC = col + j;
//             if(board[actualR][actualC]==charvalue){
//                 return false;
//             }
//         }
//        }
//        return true;

//     }
//     static boolean  Sudokusolver(char[][]board){
//         int [] emptycells = new int [2];
//         if(!isEmptycell(board, emptycells)){
//             return true;
//         }

//         int r = emptycells[0];
//         int c = emptycells[1];
//         for(int v = 1; v<=9; v++){
//             char charvalue = (char)(v +'0');
//             if(isSafe(r , c,charvalue, board)){
//                 board[r][c] = charvalue;

//                 // recursion call
//                 if(Sudokusolver(board) == true){
//                     return true;
//                 }

//                 board[r][c] = '.';
//             }
//         }
//         return false;


//     }
//     public void solveSudoku(char[][] board) {
//         Sudokusolver(board);
//     }
// }