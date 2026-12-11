package Arrays;

import java.util.HashSet;
import java.util.Set;


// Oprimized
class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') continue;

                int bit = 1 << (ch - '1');
                int box = (r / 3) * 3 + (c / 3);

                if ((rows[r] & bit) != 0 || (cols[c] & bit) != 0 || (boxes[box] & bit) != 0) {
                    return false;
                }

                rows[r] |= bit;
                cols[c] |= bit;
                boxes[box] |= bit;
            }
        }
        return true;
    }
}

// kind of Brute force
// class Solution {
//     public boolean isValidSudoku(char[][] board) {

//         if(board.length == 0 || board[0].length == 0) return false;

//         for(int i=0; i<board.length; i++) {
//             if(!isValidRow(i, board)) return false;
//         }

//         for(int i=0; i<board[0].length; i++) {
//             if(!isValidCol(i, board)) return false;
//         }
//         for(int i=0; i<board.length; i = i+3) {
//             for(int j=0; j<board[0].length; j=j+3) {
//                 if(!isValidSubBox(i, j, board) ) {
//                     return false;
//                 }
//             }
//         }

//         return true;
//     }

//     boolean isValidRow(int row, char[][] board) {
//         Set<Character> set = new HashSet<>();
//         for(int i=0; i<board[row].length; i++) {
//             if(set.contains(board[row][i])) return false;
//             if(board[row][i] != '.') set.add(board[row][i]);
//         }

//         return true;
//     }

//     boolean isValidCol(int col, char[][] board) {
//         Set<Character> set = new HashSet<>();
//         for(int i=0; i<board.length; i++) {
//             if(set.contains(board[i][col])) return false;
//             if(board[i][col] != '.') set.add(board[i][col]);
//         }

//         return true;
//     }

//     boolean isValidSubBox(int row, int col, char[][] board) {

//         Set<Character> set = new HashSet<>();
//         for(int i=3*row/3; i<3*row/3+3; i++) {
//             for(int j=3*col/3; j<3*col/3+3; j++) {
//                 if(set.contains(board[i][j])) return false;
//                 if(board[i][j] != '.') set.add(board[i][j]);
//             }
//         }

//         return true;
//     }
// }