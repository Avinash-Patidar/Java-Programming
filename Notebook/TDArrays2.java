//search an element in 2-D array

// import java.util.*;
// public class TDArrays2{
//     public static boolean search(int arr[][],int search_value)
//     {
//      for(int i=0;i<arr.length;i++)
//      {
//         for(int j=0;j<arr[i].length;j++)
//         {
//             if(arr[i][j]==search_value){
//                 System.out.println(search_value+" found at cell("+i+","+j+")");
//                 return true;
//             }
//         }
//      }
//      System.out.println(search_value+" not found inside 2-D array!!");
//      return false;
//     }

//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the search value :");
//         int search_value=sc.nextInt();

//         int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//              System.out.print(arr[i][j]+"\t");
//             }
//             System.out.println();
//         }
         
//         search(arr,search_value); 
//     }
// }

//2-D array as a function parameter

// import java.util.*;
// public class TDArrays2{
//     public static void changeArr(int arr[][])
//     {
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//                 arr[i][j]=2*arr[i][j];
//             }
//         }
//     }

//     public static void main(String args[]){

//         int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
//         System.out.println("original array :");
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//              System.out.print(arr[i][j]+"\t");
//             }
//             System.out.println();
//         }
         
//         changeArr(arr);

//         System.out.println("changed array :");
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//              System.out.print(arr[i][j]+"\t");
//             }
//             System.out.println();
//         }
//     }
// }