//reverse of an array

// import java.util.*;
// public class Arrays7{
//     public static void main(String args[]){
//        int arr[]={1,2,3,4,5};
       
//        System.out.println("original array :");
//        for(int i=0;i<arr.length;i++){
//         System.out.print(arr[i]+" ");
//        }
//       System.out.println();

//        reverseArray(arr);

//        System.out.println("reversed array :");
//        for(int i=0;i<arr.length;i++){
//         System.out.print(arr[i]+" ");
//        }
//       System.out.println();
//     }

//     //two pointer approach
//     public static void reverseArray(int arr[])
//     {
//       int st=0;
//       int end=arr.length-1;
//       while(st<end)
//       {
//         int temp=arr[end];
//         arr[end]=arr[st];
//         arr[st]=temp;

//         // arr[st]=arr[st]+arr[end];
//         // arr[end]=arr[st]-arr[end];
//         // arr[st]=arr[st]-arr[end];

//         st++;
//         end--;
//       }
//     }
// }

// import java.util.*;
// public class Arrays7{
//     public static void main(String args[]){
//        int arr[]={1,2,3,4};
       
//        System.out.println("original array :");
//        for(int i=0;i<arr.length;i++){
//         System.out.print(arr[i]+" ");
//        }
//       System.out.println();

//        reverseArray(arr);

//        System.out.println("reversed array :");
//        for(int i=0;i<arr.length;i++){
//         System.out.print(arr[i]+" ");
//        }
//       System.out.println();//4 2 3 1
//     }

//     //two variable approach
//     public static void reverseArray(int arr[])
//     {
//        int n=arr.length;
//        for(int i=0;i<n/2;i++){
//         int firstValue=arr[i];
//         int lastValue=arr[n-i-1];

//         arr[i]=lastValue;
//         arr[n-i-1]=firstValue;
//        }
//     }
// }

//reverse an array with the help of another array

// import java.util.*;
// public class Arrays7{
//     public static void main(String args[]){
//        int arr[]={1,2,3,-1,5,6,7};
//        int n=arr.length;
//        int rev[]=new int[n];
       
//        System.out.println("original array :");
//        for(int i=0;i<n;i++){
//         System.out.print(arr[i]+" ");
//        }
//       System.out.println();

//        //copy elements
//        for(int i=n-1;i>=0;i--){
//           rev[n-i-1]=arr[i];
//        }

//        System.out.println("reversed array :");
//        for(int i=0;i<n;i++){
//         System.out.print(rev[i]+" ");
//        }
//       System.out.println();
//     }
// }
