//find the index of first occurrence of a given element

// public class Recursion5{
//     public static int search(int arr[],int i,int key)
//     {
//       if(i==arr.length){
//         return -1;
//       }

//       if(arr[i]==key){
//         return i;
//       }

//       return search(arr,i+1,key);
//     }

//     public static void main(String args[]){
//         int arr[]={1,2,3,4,1,3,5,5};
//         int target=3;

//         int index=search(arr,0,target);
//         if(index==-1){
//             System.out.println(target+" not found inside array!!");
//         }
//         else{
//             System.out.println(target+" found at index :"+index);
//         }
//     }
// }

//find the index of last occurrence of a given element

// public class Recursion5{
//     public static int search(int arr[],int i,int key)
//     {
//         if(i==arr.length){
//             return -1;
//         }

//         int index=search(arr,i+1,key);

//         if(index==-1&&arr[i]==key){
//             return i;
//         }

//         return index;
//     }

//     public static void main(String args[]){
//         int arr[]={1,5,8,7,8};
//         int target=8;

//         int index=search(arr,0,target);
//         if(index==-1){
//             System.out.println(target+" not found inside array!!");
//         }
//         else{   
//             System.out.println(target+" found at index :"+index);
//         }
//     }
// }