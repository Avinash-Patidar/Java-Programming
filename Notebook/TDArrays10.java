//staircase search algorithm

// import java.util.*;
// public class TDArrays10{
//     public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.print("enter the search value :");
//     int search_value=sc.nextInt();

//     int arr[][]={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
//     staircaseSearch(arr,search_value);
//    }

//    public static boolean staircaseSearch(int arr[][],int search_value)
//    {
//      int m=arr.length;
//      int n=arr[0].length;

//      int row=0;int column=n-1;

//      while(row<m && column>=0)
//      {
//         if(search_value==arr[row][column]){
//             System.out.println(search_value+" found at cell("+row+","+column+")");
//             return true;
//         }
//         else if(search_value<arr[row][column]){
//             column--;
//         }
//         else{
//             row++;
//         }
//      }
//      System.out.println(search_value+" NOT FOUND!!");
//      return false;
//    }
// }

// import java.util.*;
// public class TDArrays10{
//     public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.print("enter the search value :");
//     int search_value=sc.nextInt();

//     int arr[][]={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
//     staircaseSearch(arr,search_value);
//    }

//    public static boolean staircaseSearch(int arr[][],int search_value)
//    {
//      int m=arr.length;
//      int n=arr[0].length;

//      int row=m-1;int column=0;
     
//      while(row>=0 && column<n)
//      {
//         if(search_value==arr[row][column]){
//             System.out.println(search_value+" found at cell("+row+","+column+")");
//             return true;
//         }
//         else if(search_value<arr[row][column]){
//             row--;
//         }
//         else{
//             column++;
//         }
//      }
//      System.out.println(search_value+" NOT FOUND!!");
//      return false;
//    }
// }