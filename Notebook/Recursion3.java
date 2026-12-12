//check if a given array is sorted or not(ascending order)

// public class Recursion3{
//     public static void main(String args[]){
//         int arr[]={1,2,3,4,5};
//         boolean isSorted=false;
//         for(int i=0;i<arr.length-1;i++)
//         {
//             if(arr[i]>arr[i+1]){
//                 isSorted=true;
//                 break;
//             }
//         }
//         if(isSorted==false){
//             System.out.println("Array is sorted!!");
//         }
//         else{
//             System.out.println("Array is not sorted!!");
//         }
//     }
// }

// public class Recursion3{
//     public static boolean isSorted(int arr[],int i)
//     {
//       if(i==arr.length-1){
//         return true;
//       }

//       if(arr[i]>arr[i+1]){
//         return false;
//       }

//       return isSorted(arr,i+1);
//     }

//     public static void main(String args[]){
//         int arr[]={1,2,3,4,5};
//         boolean result=isSorted(arr,0);

//         if(result){
//             System.out.println("Array is sorted!!");
//         }
//         else{
//             System.out.println("Array is not sorted!!");
//         }
//     }
// }