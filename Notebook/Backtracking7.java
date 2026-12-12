// //N-knights Problem

// public class Backtracking7{
//     public static void nKnights(char board[][],int row,int col,int knightsLeft)
//     {
//      if(knightsLeft==0){
//         count++;
//         printBoard(board);
//         return;
//      }

//      if(row==board.length){
//         return;
//      }

//      if(col==board.length){
//         nKnights(board,row+1,0,knightsLeft);
//         return;
//      }

//      if(isSafe(board,row,col))
//      {
//         board[row][col]='K';
//         nKnights(board,row,col+1,knightsLeft-1);
//         board[row][col]='X';
//      }

//      nKnights(board,row,col+1,knightsLeft);
//     }

//     public static boolean isSafe(char board[][],int row,int col)
//     {
//         int arr[][]={{-2,-1},{-2,1},{-1,-2},{-1,2}};

//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<1;j++)
//             {
//                 int newRow=row+arr[i][j];//-2
//                 int newCol=col+arr[i][j+1];//-1

//                 if(newRow>=0&&newCol>=0&&newCol<board.length)
//                 {
//                     if(board[newRow][newCol]=='K'){
//                         return false;
//                     }
//                 }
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
//                System.out.print(board[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }
    
//     static int count=0;
//     public static void main(String args[]){
//         int n=2;
//         char board[][]=new char[n][n];
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//                board[i][j]='X';
//             }
//         }

//         nKnights(board,0,0,n);
//         System.out.println("total number of ways to place N Knights :"+count);
//     }
// }

// public class Backtracking7{
//     public static void nKnights(char board[][],int row,int col,int knightsLeft)
//     {
//      if(knightsLeft==0){
//         count++;
//         printBoard(board);
//         return;
//      }

//      if(row==board.length){
//         return;
//      }

//      if(col==board.length){
//         nKnights(board,row+1,0,knightsLeft);
//         return;
//      }

//      if(isSafe(board,row,col))
//      {
//         board[row][col]='K';
//         nKnights(board,row,col+1,knightsLeft-1);
//         board[row][col]='X';
//      }

//      nKnights(board,row,col+1,knightsLeft);
//     }

//     public static boolean isSafe(char board[][],int row,int col)
//     {
//         int arr[][]={{-2,-1},{-2,1},{-1,-2},{-1,2}};

//         for(int[] linear_arr : arr)
//         {
//                 int newRow=row+linear_arr[0];//-2
//                 int newCol=col+linear_arr[1];//-1

//                 if(newRow>=0&&newCol>=0&&newCol<board.length)
//                 {
//                     if(board[newRow][newCol]=='K'){
//                         return false;
//                     }
//                 }
//         }
//         return true;
//     }

//     public static void printBoard(char board[][])
//     {
//         System.out.println("-----chess board"+count+"-----");
//         for(char[] linear_arr : board)
//         {
//             for(char ch : linear_arr)
//             {
//                System.out.print(ch+" ");
//             }
//             System.out.println();
//         }
//     }
    
//     static int count=0;
//     public static void main(String args[]){
//         int n=3;
//         char board[][]=new char[n][n];
//         for(int i=0;i<board.length;i++)
//         {
//             for(int j=0;j<board[i].length;j++)
//             {
//                board[i][j]='X';
//             }
//         }

//         nKnights(board,0,0,n);
//         System.out.println("total number of ways to place N Knights :"+count);
//     }
// }

//about 1-D and 2-D array

// public class Backtracking7{
//     public static void main(String args[]){
//         // int arr[]={1,2,3,4,5};

//         // char arr[]={'a','e','i','o','u'};

//         // System.out.println(arr);

//         // for(int i=0;i<arr.length;i++)
//         // {
//         //     System.out.print(arr[i]+" ");
//         // }
//         // System.out.println();

//         // for(char value : arr)
//         // {
//         //   System.out.print(value+" ");
//         // }
//         // System.out.println();

//         // int arr[][]={{1,2,3},{4,5,6},{7,8,9},{10,11,12}};//4*3
//         // char arr[][]={{'a','b','c'},{'d','e','f'},{'g','h','i'},{'j','k','l'}};

//         // System.out.println(arr);
//         // System.out.println(arr[0]);
//         // System.out.println(arr[1]);
//         // System.out.println(arr[2]);
//         // System.out.println(arr[3]);

//         // for(int i=0;i<arr.length;i++)
//         // {
//         //     for(int j=0;j<arr[i].length;j++)
//         //     {
//         //         System.out.print(arr[i][j]+" ");
//         //     }
//         //     System.out.println();
//         // }

//         // for(int[] linear_arr : arr)
//         // {
//         //     for(int value : linear_arr)
//         //     {
//         //      System.out.print(value+" ");
//         //     }
//         //     System.out.println();
//         // }

//         // for(char[] linear_arr : arr)
//         // {
//         //     for(char ch : linear_arr)
//         //     {
//         //      System.out.print(ch+" ");
//         //     }
//         //     System.out.println();
//         // }
//     }
// }