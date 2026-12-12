//print all pairs of a given list(of any order) :-

// import java.util.*;

// public class ArrayList9{
//     public static void pairs(ArrayList<Integer> list)
//     { 
//       for(int i=0;i<list.size();i++)
//       {
//         for(int j=(i+1);j<list.size();j++)
//         {
//             System.out.print("("+list.get(i)+","+list.get(j)+") ");
//         }
//         System.out.println();
//       }

//     }
//     public static void main(String args[]){
//         ArrayList<Integer> list=new ArrayList<>();
//         //[2,4,6,8,10]
//         list.add(2);
//         list.add(4);
//         list.add(6);
//         list.add(8);
//         list.add(10);
        
//         pairs(list);
//     }
// }

// //find the pair exists or not in the given list(of any order), which elements sum is equal to the given target :-

// import java.util.*;

// public class ArrayList9{
//     public static boolean pairSum(ArrayList<Integer> list,int target)
//     {
//       for(int i=0;i<list.size();i++)
//       {
//         for(int j=(i+1);j<list.size();j++)
//         {
//             if((list.get(i)+list.get(j))==target){
//                 return true;
//             }
//         }
//       }
//       return false;
//     }

//     public static void main(String args[]){
//         ArrayList<Integer> list=new ArrayList<>();
//         //[2,4,6,8,10]
//         list.add(2);
//         list.add(4);
//         list.add(6);
//         list.add(8);
//         list.add(10);
        
//         int target=18;

//         boolean result=pairSum(list,target);
//         if(result){
//             System.out.println("such type of pair exists!!");
//         }
//         else{
//             System.out.println("such type of pair does not exists!!");
//         }
//     }
// }

// //find the pair exists or not in the given sorted list(in ascending order), which elements sum is equal to the given target :-

// import java.util.*;

// public class ArrayList9{
//     public static boolean pairSum(ArrayList<Integer> list,int target)
//     {
//       int st=0,end=list.size()-1;

//       while(st<end)
//       {
//         if((list.get(st)+list.get(end))==target){
//             return true;
//         }

//         if((list.get(st)+list.get(end))<target){
//             st++;
//         }
//         else{
//             end--;
//         }
//       }
//       return false;
//     }

//     public static void main(String args[]){
//         ArrayList<Integer> list=new ArrayList<>();
//         //[2,4,6,8,10]
//         list.add(2);
//         list.add(4);
//         list.add(6);
//         list.add(8);
//         list.add(10);
        
//         int target=9;

//         boolean result=pairSum(list,target);
//         if(result){
//             System.out.println("such type of pair exists!!");
//         }
//         else{
//             System.out.println("such type of pair does not exists!!");
//         }
//     }
// }