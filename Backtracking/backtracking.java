// public class backtracking {

//     // Array Backtracking

//     public static void changeArr(int arr[], int i, int val) {
//         //Base Case
//         if(i==arr.length) {
//             printArr(arr);
//             return;
//         }
//         //Recursive Case
//         arr[i] = val;
//         changeArr(arr, i+1, val+1);
//         arr[i] -=2;

//     }
//     public static void printArr(int arr[]) {
//         for(int i=0; i<arr.length; i++) {
//             System.out.println(arr[i]+ " ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int arr[] = new int[5];
//         changeArr(arr, 0, 1);
//         printArr(arr);
//     }

//     // Find Subsets

//     public static void findSubset(String str, String ans, int i) {
//         // Base Case
//         if(i==str.length()) {

//             if(ans.length()==0) {
//                 System.out.println("null");
//             } else {
//                 System.out.println(ans);
//             }
//             return;
//         }

//         // Yes Choice
//         findSubset(str, ans+str.charAt(i), i+1);
//         // No Choice
//         findSubset(str, ans, i+1);
//     }

//     public static void main(String[] args) {
//         String str = "abc";
//         findSubset(str, "", 0);
//     }

//     // Find Permutations

//     public static void findPermutations(String str, String ans) {
//         // Base Case
//         if(str.length()==0) {
//             System.out.println(ans);
//             return;
//         }
//         // Recursion
//         for(int i=0; i<str.length();i++) {
//             char curr = str.charAt(i);
//             // "abcde" => ab+de = "abde"; to remove c
//             String newStr = str.substring(0,i) + str.substring(i+1);
//             findPermutations(newStr, ans+curr);
//         }
//     }
//     public static void main(String[] args) {
//         String str = "abc";
//         findPermutations(str, "");
//     }


//     // N Queens Problem 

//     // Step-1 (Possible Position to place queens -> row blocked) n=2

//     public static boolean isSafe(char board[][], int row, int col) {
//         // Vertical Up
//         for(int i=row-1; i>=0; i--) {
//             if(board[i][col]=='Q') {
//                 return false;
//             }
//         }
//         // Left Diagonal up
//         for(int i=row-1, j=col-1; i>=0 && j>=0; i--,j-- ) {
//             if(board[i][j]=='Q') {
//                 return false;
//             }
//         }
//         // Right Diagonal Up
//         for(int i=row-1, j=col+1; i>=0 && j<board.length; i--,j++ ) {
//             if(board[i][j]=='Q') {
//                 return false;
//             }
//         }
//         return true;
//     }

//     // All Solution 

//     public static void nQueens(char board[][], int row) {
//         // Base Case
//         if(row ==  board.length) {
//             printBoard(board);
//             count++; // increment count 
//             return;
//         }
//         // Column loop
//         for(int j=0;j<board.length;j++) {
//             if(isSafe(board, row, j)) {
//                 board [row][j] = 'Q';
//                 nQueens(board, row+1); // Function Call
//                 board [row][j] = 'x';   // Backtracking 
//             }
//         }
//     }

//     // One Solution 

//     public static boolean nQueens(char board[][], int row) {
//         // Base Case
//         if(row ==  board.length) {
//            // printBoard(board);
//             count++; // increment count 
//             return true;
//         }
//         // Column loop
//         for(int j=0;j<board.length;j++) {
//             if(isSafe(board, row, j)) {
//                 board [row][j] = 'Q';
//                 if(nQueens(board, row+1)) {
//                     return true;
//                 } // Function Call

//                 board [row][j] = 'x';   // Backtracking 
//             }
//         }
//         return false;
//     }

//     public static void printBoard(char board[][]) {
//         System.out.println(" -------Chess Board------- ");
//         for (int i=0; i<board.length; i++) {
//             for(int j=0; j<board.length; j++) {
//                 System.out.print(board[i][j] + " ");
//             }
//             System.out.println();
//         } 
//     }

//     static int count=0; // to count number of ways 

//     public static void main(String[] args) {
//         int n =4;
//         char board[][] = new char[n][n];
        
//         // Initialize

//         for(int i=0;i<n;i++) {
//             for(int j=0;j<n;j++) {
//                 board[i][j]= 'x';
//             }
//         }

//         // nQueens(board, 0);

//         // System.out.println("Total number of ways to place N Queen is : " + count);

//         if(nQueens(board, 0)) {
//             System.out.println("Solution Exist : ");
//             printBoard(board);
//         } else {
//             System.out.println("Solution doesn't exist..");
//         }

//     }

//     // Grid Ways 

//     public static int gridWays(int i, int j, int n, int m) {
//         // Base Case
//         if(i==n-1 && j==m-1) { // corner/ target cell
//             return 1;
//         } else if(i==n|| j==m) {
//             return 0;
//         }
//         // Recursion Call
//         // int w1 = gridWays(i+1, j, n, m);
//         // int w2 = gridWays(i, j+1, n, m);
//         return gridWays(i+1, j, n, m)+gridWays(i, j+1, n, m);
//     }

//     public static void main(String[] args) {
//         int n=3, m=3;
//         System.out.println("Total number of ways = " + gridWays(0, 0, n, m));
//     }

//     // Sudoku

//     public static boolean isSafe(int sudoku[][], int row, int col, int digit) {
//         // Column
//         for(int i=0; i<9;i++) {
//             if(sudoku[i][col]==digit) {
//                 return false;
//             }
//         }

//         // Row
//         for(int j=0;j<9;j++) {
//             if(sudoku[row][j]==digit) {
//                 return false;
//             }
//         }

//         // Grid
//         int sr = (row/3)*3;
//         int sc = (col/3)*3;
//         // 3x3 grid
//         for(int i=sr; i<sr+3;i++) {
//             for(int j=sc; j<sc+3; j++) {
//                 if(sudoku[i][j]==digit) {
//                     return false;
//                 }
//             }
//         }
//         return true;
//     }

//     public static boolean sudokuSolver(int sudoku[][], int row, int col) {
//         // Base Case
//         if(row==9) {
//             return true;
//         } 

//         // Recursion
//         int nextRow = row, nextCol = col+1;
//         if(col+1==9) {
//             nextRow=row+1;
//             nextCol = 0;
//         }

//         if(sudoku[row][col] !=0) {
//             return sudokuSolver(sudoku, nextRow, nextCol);
//         }

//         for(int digit=1; digit<=9;digit++) {
//             if(isSafe(sudoku,row,col,digit)) {
//                 sudoku[row][col]=digit;
//                 if(sudokuSolver(sudoku, nextRow, nextCol)) {
//                     return true;
//                 }
//                 sudoku[row][col]=0;
//             }
//         }
//         return false;
//     }

//     public static void printSudoku(int sudoku[][]) {
//         for(int i=0; i<sudoku.length; i++) {
//             for(int j=0; j<sudoku.length; j++) {
//                 System.out.print(sudoku[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {
//         int sudoku [][] = {{0,0,8,0,0,0,0,0,0},
//         {4,9,0,1,5,7,0,0,2},
//         {0,0,3,0,0,4,1,9,0},
//         {1,8,5,0,6,0,0,2,0},
//         {0,0,0,0,2,0,0,6,0},
//         {9,6,0,4,0,5,3,0,0},
//         {0,3,0,0,7,2,0,0,4},
//         {0,4,9,0,3,0,0,5,7},
//         {8,2,7,0,0,9,0,1,3} };

//         if(sudokuSolver(sudoku, 0, 0)) {
//             System.out.println("Solution Exist.....");
//             printSudoku(sudoku);
//         } else {
//             System.out.println("Solution Doesn't Exist...");
//         }
//     }
// }
