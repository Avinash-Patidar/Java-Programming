//spiral matrix

// public class TDArrays4{
//     public static void spiralMatrix(int arr[][])
//     {
//         int m=arr.length,n=arr[0].length;

//         int srow=0,scolumn=0,erow=m-1,ecolumn=n-1;

//         while(srow<=erow && scolumn<=ecolumn)
//         {
//             //top
//             for(int j=scolumn;j<=ecolumn;j++)
//             {
//                 System.out.print(arr[srow][j]+" ");
//             }
//             //right
//             for(int i=srow+1;i<=erow;i++)
//             {
//                 System.out.print(arr[i][ecolumn]+" ");
//             }
//             //bottom
//             for(int j=ecolumn-1;j>=scolumn;j--)
//             {
//                 if(srow==erow){
//                     break;
//                 }
//                 System.out.print(arr[erow][j]+" ");
//             }
//             //left
//             for(int i=erow-1;i>=srow+1;i--)
//             {
//                 if(scolumn==ecolumn){
//                     break;
//                 }
//                 System.out.print(arr[i][scolumn]+" ");
//             }
//             srow++;scolumn++;erow--;ecolumn--;
//         }
//         System.out.println();
//     }

//     public static void main(String args[]){
//         int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
//         System.out.println("original array: ");
//         for(int i=0;i<arr.length;i++)
//         {
//             for(int j=0;j<arr[i].length;j++)
//             {
//                 System.out.print(arr[i][j]+"\t");
//             }
//             System.out.println();
//         }

//         System.out.println("spiral order will be :");
//         spiralMatrix(arr);
//     }
// }