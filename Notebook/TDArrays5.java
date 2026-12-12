//diagonal sum

// public class TDArrays5{

//     // public static int diagonslSum(int arr[][])
//     // {
//     //  int n=arr.length;
//     //  int sum=0;
//     //  for(int i=0;i<n;i++)
//     //  {
//     //     for(int j=0;j<n;j++)
//     //     {
//     //         if(i==j){
//     //             sum=sum+arr[i][j];
//     //         }
//     //         else if(j==n-i-1){
//     //             sum=sum+arr[i][j];
//     //         }
//     //     }
//     //  }
//     //  return sum;
//     // }

//     public static int diagonslSum(int arr[][])
//     {
//         int n=arr.length;
//         int sum=0;
//         for(int i=0;i<n;i++)
//         {
//           sum=sum+arr[i][i];
//           if(i != n-i-1){
//            sum=sum+arr[i][n-i-1];
//           }
//         }
//         return sum;
//     }

//     public static void main(String args[]){
//         int arr[][]={{1,2,3},{4,5,6},{7,8,9}};

//         int result=diagonslSum(arr);
//         System.out.println("sum of diagonal elements :"+result);
//     }
// }