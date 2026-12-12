//syntax :-
/*
  data_type array_name[][];
  data_type array_name[][]={linear array separated by coma's};
  and
  data_type array_name[][];
  array_name=new data_type[row_size][column_size];
  or
  data_type array_name[][]=new data_type[row_size][column_size];
*/

// public class TDArrays1{
//     public static void main(String args[]){
//         //   int arr[][];

//           int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};

//         //   System.out.println(arr[0][0]);//1
//         //   System.out.println(arr[2][3]);//12

//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//                 System.out.print(arr[i][j]+" ");
//             }
//           System.out.println();
//         }
//     }
// }

// import java.util.*;
// public class TDArrays1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int arr[][]=new int[3][4];

//         //input
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//                 System.out.print("enter the value of cell("+i+","+j+"): ");
//                 arr[i][j]=sc.nextInt();
//             }
//         }
        
//         //output
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//                 System.out.print(arr[i][j]+"\t");
//             }
//           System.out.println();
//         }
//     }
// }

//jagged array concept

// public class TDArrays1{
//     public static void main(String args[]){
//         int arr[][]={{1},{5,6},{9,10,11}};

//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//                 System.out.print(arr[i][j]+"\t");
//             }
//             System.out.println();
//         }
//     }
// }