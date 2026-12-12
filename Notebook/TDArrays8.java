//binary search algorithm on 2-D array(only row wise sorted,not global sorted)

// import java.util.*;
// public class TDArrays8{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the search value :");
//         int search_value=sc.nextInt();

//         int arr[][]={{1,2,3,4},{5,7,9,11},{6,8,10,12},{13,14,15,16}};
//         binarySearch(arr,search_value);
//     }

//     //O(m)
//     public static boolean binarySearch(int arr[][],int search_value)
//     {
//       for(int i=0;i<arr.length;i++)
//       {
//         int result=binarySearchRowWise(arr[i],search_value);
//         if(result!=-1){
//             System.out.println(search_value+" found at cell("+i+","+result+")");
//             return true;
//         }
//       }
//       System.out.println(search_value+" NOT FOUND!!");
//       return false;
//     }
   
//     //O(logn)
//     public static int binarySearchRowWise(int arr[],int search_value)
//     {
//         int n=arr.length;
//         int start=0;int end=n-1;

//         while(start<=end)
//         {
//             int mid=start+(end-start)/2;
//             if(search_value==arr[mid]){
//                 return mid;
//             }
//             else if(search_value<arr[mid]){
//                 end=mid-1;
//             }
//             else{
//                 start=mid+1;
//             }
//         }
//         return -1;
//     }
// }

// import java.util.*;
// public class TDArrays8{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the search value :");
//         int search_value=sc.nextInt();

//         int arr[][]={{1,2,3,4},{5,7,9,11},{6,8,10,12},{13,14,15,16}};
//         binarySearch(arr,search_value);
//     }

//     //O(m)
//     public static boolean binarySearch(int arr[][],int search_value)
//     {
//       for(int i=0;i<arr.length;i++)
//       {
//         int result=binarySearchRowWise(arr,search_value,i);
//         if(result!=-1){
//             System.out.println(search_value+" found at cell("+i+","+result+")");
//             return true;
//         }
//       }
//       System.out.println(search_value+" NOT FOUND!!");
//       return false;
//     }
   
//     //O(logn)
//     public static int binarySearchRowWise(int arr[][],int search_value,int row)
//     {
//         int n=arr.length;
//         int start=0;int end=n-1;

//         while(start<=end)
//         {
//             int mid=start+(end-start)/2;
//             if(search_value==arr[row][mid]){
//                 return mid;
//             }
//             else if(search_value<arr[row][mid]){
//                 end=mid-1;
//             }
//             else{
//                 start=mid+1;
//             }
//         }
//         return -1;
//     }
// }