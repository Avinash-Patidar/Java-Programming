//linear search algorithm

// import java.util.*;
// public class Arrays3{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter the search value :");
//         int search_value=sc.nextInt();

//         int arr[]={1,2,3,4,5};

//         int index=linearSearch(arr,search_value);
//         if(index==-1){
//             System.out.println(search_value+" not found in an array!!");
//         }
//         else{
//             System.out.println(search_value+" found at index :"+index);
//         }
//     }

//     public static int linearSearch(int arr[],int search_value)
//     {
//      for(int i=0;i<arr.length;i++){
//         if(search_value==arr[i]){
//             return i;
//         }
//      }
//      return -1;
//     }
// }

//binary search algorithm

// import java.util.*;
// public class Arrays3{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter the search value :");
//         int search_value=sc.nextInt();

//         int arr[]={1,2,3,4,5};
//         int index=binarySearch(arr,search_value);

//         if(index==-1){
//             System.out.println(search_value+" not found in an array!!");
//         }
//         else{
//             System.out.println(search_value+" found at index :"+index);
//         }
//     }

//     public static int binarySearch(int arr[],int search_value)
//     {
//       int start=0;
//       int end=arr.length-1;
//       while(start<=end)
//       {
//         int mid=start+(end-start)/2;

//         if(search_value==arr[mid]){
//             return mid;
//         }
//         else if(search_value<arr[mid]){
//            end=mid-1;
//         }
//         else{
//             start=mid+1;
//         }
//       }
//       return -1;
//     }
// }