// // find the pair exists or not in a given sorted and rotated list, which elements sum is equal to the given target :-

// import java.util.*;
// public class ArrayList10{
//     public static boolean pairSum(ArrayList<Integer> list,int target)
//     {
//         int n=list.size();
//         int bp=-1;
//         for(int i=0;i<list.size();i++)
//         {
//             if(list.get(i)>list.get(i+1))
//             {
//                 bp=i;
//                 break;
//             }
//         }
        
//         // int i=0;
//         // while(list.get(i)<=list.get(i+1))
//         // {
//         //   i++;
//         // }
//         // int bp=i;

//         int st=bp+1;
//         int end=bp;

//         while(st!=end)
//         {
//             if((list.get(st)+list.get(end))==target){
//                 return true;
//             }
//             else if((list.get(st)+list.get(end))<target){
//                 st=(st+1)%n;
//             }else{
//                 end=(end-1+n)%n;
//             }
//         }
//         return false;
//     }

//     public static void main(String args[]){
//         ArrayList<Integer> list=new ArrayList<>();
//         //[11,15,6,8,9,10]
//         list.add(11);
//         list.add(15);
//         list.add(6);
//         list.add(8);
//         list.add(9);
//         list.add(10);

//         int target=19;
//         boolean result=pairSum(list,target);
//         if(result){
//               System.out.println("pair exists!!");
//         }
//         else{
//               System.out.println("pair does not exists!!");
//         }
//     }
// }