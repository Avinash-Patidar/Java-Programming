//binary search algorithm on 2-D array(whole sorted)

// import java.util.*;
// public class TDArrays7{
//     public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.println("enter the search value :");
//     int search_value=sc.nextInt();

//     int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
//     binarySearch(arr,search_value);
//    }

//    //O(logm)
//    public static boolean binarySearch(int arr[][],int search_value)
//    {
//      int m=arr.length;int n=arr[0].length;

//      int startRow=0;int endRow=m-1;

//      while(startRow<=endRow)
//      {
//        int midRow=startRow+(endRow-startRow)/2;
//        if(search_value>=arr[midRow][0]&&search_value<=arr[midRow][n-1]){
//           return binarySearchRowWise(arr,search_value,midRow);
//        }
//        else if(search_value>arr[midRow][n-1]){
//          startRow=midRow+1;
//        }
//        else{
//         endRow=midRow-1;
//        }
//      }
//      System.out.println(search_value+" NOT FOUND!!");
//      return false;
//    }

//    //O(logn)
//    public static boolean binarySearchRowWise(int arr[][],int search_value,int row)
//    {
//      int n=arr[0].length;
//      int start=0;
//      int end=n-1;

//      while(start<=end)
//      {
//         int mid=start+(end-start)/2;

//         if(search_value==arr[row][mid]){
//             System.out.println(search_value+" found at cell("+row+","+mid+")");
//             return true;
//         }
//         else if(search_value<arr[row][mid]){
//             end=mid-1;
//         }
//         else{
//             start=mid+1;
//         }
//      }
//      System.out.println(search_value+" NOT FOUND!!");
//      return false;
//    }
// }

// import java.util.*;
// public class TDArrays7{
//     public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.println("enter the search value :");
//     int search_value=sc.nextInt();

//     int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
//     binarySearch(arr,search_value);
//    }

//    //O(logm)
//    public static boolean binarySearch(int arr[][],int search_value)
//    {
//      int m=arr.length;int n=arr[0].length;

//      int startRow=0;int endRow=m-1;

//      while(startRow<=endRow)
//      {
//        int midRow=startRow+(endRow-startRow)/2;
//        if(search_value>=arr[midRow][0]&&search_value<=arr[midRow][n-1]){
//           return binarySearchRowWise(arr[midRow],search_value,midRow);
//        }
//        else if(search_value>arr[midRow][n-1]){
//          startRow=midRow+1;
//        }
//        else{
//         endRow=midRow-1;
//        }
//      }
//      System.out.println(search_value+" NOT FOUND!!");
//      return false;
//    }

//    //O(logn)
//    public static boolean binarySearchRowWise(int arr[],int search_value,int midRow)
//    {
//      int n=arr.length;
//      int start=0;
//      int end=n-1;

//      while(start<=end)
//      {
//         int mid=start+(end-start)/2;

//         if(search_value==arr[mid]){
//             System.out.println(search_value+" found at cell("+midRow+","+mid+")");
//             return true;
//         }
//         else if(search_value<arr[mid]){
//             end=mid-1;
//         }
//         else{
//             start=mid+1;
//         }
//      }
//      System.out.println(search_value+" NOT FOUND!!");
//      return false;
//    }
// }