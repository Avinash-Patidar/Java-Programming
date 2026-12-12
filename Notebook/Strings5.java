//largest string among multiple given strings

// public class Strings5{
//     public static void main(String args[]){
//         String arr[]={"mango","apple","banana","cherry","pinapple"};

//         String largest=arr[0];
//         for(int i=1;i<arr.length;i++)
//         {
//             if(largest.compareTo(arr[i])<0){
//                 largest=arr[i];
//             }
//         }
//         System.out.println("largest string will be :"+largest);
//     }
// }

//shortest path between source(origin) and destination

// import java.util.*;
// public class Strings5{
//     public static void main(String args[]){
//         String str1="WNEENESENNN";

//         float distance=getShortestPath(str1);
//         System.out.println("shortest distance :"+distance);
//     }

//     public static float getShortestPath(String str1){
//         int x=0,y=0;
//         for(int i=0;i<str1.length();i++)
//         {
//             if(str1.charAt(i)=='E'){
//                 x++;
//             }
//             else if(str1.charAt(i)=='W'){
//                 x--;
//             }
//             else if(str1.charAt(i)=='N'){
//                 y++;
//             }
//             else{
//                 y--;
//             }
//         }
//         return (float)(Math.sqrt(x*x+y*y));
//     }
// }