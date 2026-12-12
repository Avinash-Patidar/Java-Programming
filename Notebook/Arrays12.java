//comparison based sorting algorithms
//basic sorting algorithms
//bubble sort algorithm

// public class Arrays12{
//     public static void bubbleSort(int arr[])
//     {
//      boolean isSwap=false;
//      for(int i=0;i<arr.length-1;i++)
//      {
//         for(int j=0;j<arr.length-i-1;j++)
//         {
//             if(arr[j+1]<arr[j]){
//                 //manually swapping
//                 int temp=arr[j+1];
//                 arr[j+1]=arr[j];
//                 arr[j]=temp;
//                 isSwap=true;
//             }
//         }
//      }
//      if(isSwap==false){//if array is already sorted
//         return;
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
//         int arr[]={5,4,1,3,2};

//         System.out.println("original array :");
//         printArr(arr);
//         bubbleSort(arr);
//         System.out.println("sorted array :");
//         printArr(arr);
//     }
// }

//selection sort algorithm

// public class Arrays12{
//     public static void selectionSort(int arr[])
//     {
//      for(int i=0;i<arr.length-1;i++)
//      {
//         int smallestIdx=i;
//         for(int j=(i+1);j<arr.length;j++)
//         {
//             if(arr[j]<arr[smallestIdx]){
//                 smallestIdx=j;
//             }
//         }
//         int temp=arr[smallestIdx];
//         arr[smallestIdx]=arr[i];
//         arr[i]=temp;
//      }
//     }

//     public static void printArr(int arr[])
//     {
//         for(int i=0;i<arr.length;i++)
//         {
//             System.out.print(arr[i]+" ");
//         }
//       System.out.println();
//     }

//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
         
//         System.out.println("original array :");
//         printArr(arr);
//         selectionSort(arr);
//         System.out.println("sorted array :");
//         printArr(arr);
//     }
// }

//insertion sort algorithm

// public class Arrays12{
//     public static void insertionSort(int arr[])
//     {
//       for(int i=1;i<arr.length;i++){
//         int current=arr[i];
//         int previous=i-1;

//         while(previous>=0 && arr[previous]>current)
//         {
//             arr[previous+1]=arr[previous];
//             previous--;
//         }
//         arr[previous+1]=current;
//       }
//     }

//     public static void printArr(int arr[])
//     {
//         for(int i=0;i<arr.length;i++)
//         {
//             System.out.print(arr[i]+" ");
//         }
//       System.out.println();
//     }

//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
         
//         System.out.println("original array :");
//         printArr(arr);
//         insertionSort(arr);
//         System.out.println("sorted array :");
//         printArr(arr);
//     }
// }
