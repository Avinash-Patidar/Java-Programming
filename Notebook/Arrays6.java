//all subarrays of an array

// public class Arrays6{
//     public static void main(String args[]){
//        int number[]={2,4,6,8,10};

//        printSubarrays(number);
//     }

//     public static void printSubarrays(int number[])
//     {
//       for(int i=0;i<number.length;i++)
//       {
//         for(int j=i;j<number.length;j++)
//         {
//             for(int k=i;k<=j;k++)
//             {
//                 System.out.print(number[k]+" ");
//             }
//             System.out.println();
//         }
//         System.out.println();
//       }
//     }
// }

//total subarrays of an array

// public class Arrays6{
//     public static void main(String args[]){
//        int number[]={2,4,6,8,10};

//        printSubarrays(number);
//     }

//     public static void printSubarrays(int number[])
//     {
//       int totalSubarray=0;
//       for(int i=0;i<number.length;i++)
//       {
//         for(int j=i;j<number.length;j++)
//         {
//             for(int k=i;k<=j;k++)
//             {
//                 System.out.print(number[k]+" ");
//             }
//             System.out.println();
//             totalSubarray++;
//         }
//         System.out.println();
//       }
//      System.out.println("total subarrays :"+totalSubarray);
//     }
// }

//sum of elements in a single subarray

// public class Arrays6{
//     public static void main(String args[]){
//        int number[]={2,4,6,8,10};

//        printSubarrays(number);
//     }

//     public static void printSubarrays(int number[])
//     {
//       for(int i=0;i<number.length;i++)
//       {
//         for(int j=i;j<number.length;j++)
//         {
//             int sum=0;
//             for(int k=i;k<=j;k++)
//             {
//                 System.out.print(number[k]+" ");
//                 sum=sum+number[k];
//             }
//             System.out.println("\nsum ="+sum);
//             System.out.println();
//         }
//         System.out.println();
//       }
//     }
// }

//minimun and maximum sum in all subarrays

// import java.util.*;
// public class Arrays6{
//     public static void main(String args[]){
//        int number[]={2,-4,6};

//        printSubarrays(number);
//     }

//     public static void printSubarrays(int number[])
//     {
//       int minimum=Integer.MAX_VALUE;
//       int maximum=Integer.MIN_VALUE;
//       for(int i=0;i<number.length;i++)
//       {
//         for(int j=i;j<number.length;j++)
//         {
//             int sum=0;
//             for(int k=i;k<=j;k++)
//             {
//                 System.out.print(number[k]+" ");
//                 sum=sum+number[k];
//             }
//             System.out.println("\nsum :"+sum);
//             if(minimum>sum){
//                 minimum=sum;
//             }
//             if(maximum<sum){
//                 maximum=sum;
//             }
//             System.out.println();
//         }
//         System.out.println();
//       }
//      System.out.println("minimum sum :"+minimum);
//      System.out.println("maximum sum :"+maximum);
//     }
// }

