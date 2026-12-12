//non comparison based sorting algorithms
//counting sort algorithm

// import java.util.*;
// public class Arrays13{
//     public static void countingSort(int arr[])
//     {
//      int largest=Integer.MIN_VALUE;
//      for(int i=0;i<arr.length;i++)
//      {
//         largest=Math.max(largest,arr[i]);
//      }

//      int range=largest+1;
//      int count[]=new int[range];
//      for(int i=0;i<arr.length;i++)
//      {
//         count[arr[i]]++;
//      }

//      int j=0;
//      for(int i=0;i<count.length;i++)//forward loop for ascending order and backward loop for descending order
//      {
//         while(count[i]>0)
//         {
//             arr[j]=i;
//             j++;
//             count[i]--;
//         }
//      }
//     }

//     public static void printArr(int arr[])
//     {
//      for(int i=0;i<arr.length;i++)
//      {
//         System.out.print(arr[i]+" ");
//      }
//      System.out.println();
//     }

//     public static void main(String args[]){
//         int arr[]={5,1,4,1,3,5,2};

//         System.out.println("original array :");
//         printArr(arr);
//         countingSort(arr);
//         System.out.println("sorted array :");
//         printArr(arr);
//     }
// }

// import java.util.*;
// public class Arrays13{
//     public static void countingSort(int arr[])
//     {
//      int smallest=Integer.MAX_VALUE;
//      int largest=Integer.MIN_VALUE;
//      for(int i=0;i<arr.length;i++)
//      {
//         smallest=Math.min(smallest,arr[i]);
//         largest=Math.max(largest,arr[i]);
//      }

//      int range=largest-smallest+1;
//      int count[]=new int[range];
//      for(int i=0;i<arr.length;i++)
//      {
//         count[arr[i]-smallest]++;
//      }

//      int j=0;
//      for(int i=0;i<count.length;i++)//forward loop for ascending order and backward loop for descending order
//      {
//         while(count[i]>0)
//         {
//             arr[j]=i+smallest;
//             j++;
//             count[i]--;
//         }
//      }
//     }

//     public static void printArr(int arr[])
//     {
//      for(int i=0;i<arr.length;i++)
//      {
//         System.out.print(arr[i]+" ");
//      }
//      System.out.println();
//     }

//     public static void main(String args[]){
//         int arr[]={-5,-1,-4,-2,-2};

//         System.out.println("original array :");
//         printArr(arr);
//         countingSort(arr);
//         System.out.println("sorted array :");
//         printArr(arr);
//     }
// }