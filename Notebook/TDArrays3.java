//the smallest and the largest element of an 2-D array

// import java.util.*;
// public class TDArrays3{
//     public static void main(String args[]){

//      int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
//      System.out.println("original array: ");
//      for(int i=0;i<arr.length;i++)
//      {
//         for(int j=0;j<arr[i].length;j++)
//         {
//           System.out.print(arr[i][j]+"\t");
//         }
//         System.out.println();
//      }

//      int smallest=Integer.MAX_VALUE;
//      int largest=Integer.MIN_VALUE;

//      for(int i=0;i<arr.length;i++)
//      {
//         for(int j=0;j<arr[i].length;j++)
//         {
//             if(smallest>arr[i][j]){
//                 smallest=arr[i][j];
//             }
//             if(largest<arr[i][j]){
//                 largest=arr[i][j];
//             }
//         }
//      }
//      System.out.println("smallest element in all :"+smallest);
//      System.out.println("largest element in all :"+largest);
//     }
// }

// import java.util.*;
// public class TDArrays3{
//     public static void main(String args[]){

//      int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
//      System.out.println("original array: ");
//      for(int i=0;i<arr.length;i++)
//      {
//         for(int j=0;j<arr[i].length;j++)
//         {
//           System.out.print(arr[i][j]+"\t");
//         }
//         System.out.println();
//      }

//      int smallest=Integer.MAX_VALUE;
//      int largest=Integer.MIN_VALUE;

//      for(int i=0;i<arr.length;i++)
//      {
//         for(int j=0;j<arr[i].length;j++)
//         {
//          smallest=Math.min(smallest,arr[i][j]);
//          largest=Math.max(largest,arr[i][j]);
//         }
//      }
//      System.out.println("smallest element in all :"+smallest);
//      System.out.println("largest element in all :"+largest);
//     }
// }