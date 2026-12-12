// //N-Queens Problem(finding all possible solutions)

// public class Backtracking6{
//     public static void nQueens(char board[][],int row)
//     {
//         if(row==board.length){
//             printBoard(board);
//             return;
//         }

//         for(int j=0;j<board.length;j++)
//         {
//             boolean result=isSafe(board,row,j);
//             if(result)
//             {
//                 board[row][j]='Q';
//                 nQueens(board,row+1);
//                 board[row][j]='X';
//             }
//         }
//     }

//     public static boolean isSafe(char board[][],int row,int col)
//     {
//         //vertically up
//         for(int i=row-1;i>=0;i--)
//         {
//             if(board[i][col]=='Q'){
//                 return false;
//             }
//         }
//         //diagonally left up
//         for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--)
//         {
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }
//         //diagonally right up
//         for(int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++)
//         {
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void printBoard(char board[][])
//     {
//         System.out.println("-----chess board-----");
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//                 System.out.print(board[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String args[]){
//         int n=4;
//         char board[][]=new char[n][n];
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//               board[i][j]='X';
//             }
//         }
//         printBoard(board);
//         nQueens(board,0);
//         printBoard(board);
//     }
// }

// //N-Queens Problem(count the number of all possible ways)

// public class Backtracking6{
//     public static void nQueens(char board[][],int row)
//     {
//         if(row==board.length){
//             count++;
//             printBoard(board);
//             return;
//         }

//         for(int j=0;j<board.length;j++)
//         {
//             boolean result=isSafe(board,row,j);
//             if(result)
//             {
//                 board[row][j]='Q';
//                 nQueens(board,row+1);
//                 board[row][j]='X';
//             }
//         }
//     }

//     public static boolean isSafe(char board[][],int row,int col)
//     {
//         //vertically up
//         for(int i=row-1;i>=0;i--)
//         {
//             if(board[i][col]=='Q'){
//                 return false;
//             }
//         }
//         //diagonally left up
//         for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--)
//         {
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }
//         //diagonally right up
//         for(int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++)
//         {
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void printBoard(char board[][])
//     {
//         System.out.println("-----chess board"+count+"-----");
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//                 System.out.print(board[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }

//     static int count=0;
//     public static void main(String args[]){
//         int n=4;
//         char board[][]=new char[n][n];
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//               board[i][j]='X';
//             }
//         }
//         nQueens(board,0);
//         System.out.println("total number of ways to place N Queens :"+count);
//     }
// }

// //N-Queens Problem(check if solution exists or not, if exists then print one solution)

// public class Backtracking6{
//     public static boolean nQueens(char board[][],int row)
//     {
//         if(row==board.length){
//             return true;
//         }

//         for(int j=0;j<board.length;j++)
//         {
//             boolean result=isSafe(board,row,j);
//             if(result)
//             {
//                 board[row][j]='Q';
//                 if(nQueens(board,row+1)){
//                     return true;
//                 }
//                 board[row][j]='X';
//             }
//         }
//         return false;
//     }

//     public static boolean isSafe(char board[][],int row,int col)
//     {
//         //vertically up
//         for(int i=row-1;i>=0;i--)
//         {
//             if(board[i][col]=='Q'){
//                 return false;
//             }
//         }
//         //diagonally left up
//         for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--)
//         {
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }
//         //diagonally right up
//         for(int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++)
//         {
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void printBoard(char board[][])
//     {
//         System.out.println("-----chess board-----");
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//                 System.out.print(board[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String args[]){
//         int n=6;
//         char board[][]=new char[n][n];
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//               board[i][j]='X';
//             }
//         }
        
//         boolean result=nQueens(board,0);
//         if(result){
//             System.out.println("solution exists!!");
//             printBoard(board);
//         }
//         else{
//             System.out.println("solution does not exists!!");
//         }
//     }
// }