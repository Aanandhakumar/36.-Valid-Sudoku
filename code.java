//36. Valid Sudoku in java...

class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        HashSet<String> seen = new HashSet<>();
        for(int i = 0; i<n ; i++){
            for(int j = 0; j<n; j++){
                char c = board[i][j];
                if(c=='.') continue;
                String rowKey = c + "rowKey" + i;
                String colKey = c + "colKey" + j;
                String boxKey = c + "boxKey" + (i/3) + "-" + (j/3);


                if( !seen.add(rowKey) || !seen.add(colKey) || !seen.add(boxKey)){
                    return false;
                }
            }
        }
        return true;
    }
}