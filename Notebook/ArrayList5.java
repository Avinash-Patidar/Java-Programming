//print the reverse of a given list :-

// import java.util.ArrayList;
// import java.util.Collections;

// public class ArrayList5{
//     public static void main(String args[]){
//         ArrayList<String> list=new ArrayList<>();
//         list.add("apple");
//         list.add("mango");
//         list.add("orange");
//         list.add("papaya");
//         list.add("pineapple");

//         System.out.println("original list :"+list);

//         // for(int i=list.size()-1;i>=0;i--)
//         // {
//         //     System.out.print(list.get(i)+" ");
//         // }
//         // System.out.println();

//         Collections.reverse(list);
//         System.out.println("reversed list :"+list);
//     }
// }

//swap any two elements of a given list :-

// import java.util.ArrayList;
// import java.util.Collections;

// public class ArrayList5{
//     public static void swap(ArrayList<Integer> list,int idx1,int idx2)
//     {
//       int temp=list.get(idx1);
//       list.set(idx1,list.get(idx2));
//       list.set(idx2,temp);
//     }

//     public static void main(String args[]){
//         ArrayList<Integer> list=new ArrayList<>();
//         int idx1=1,idx2=3;
//         list.add(2);
//         list.add(8);
//         list.add(6);
//         list.add(4);
//         list.add(10);

//         System.out.println("before swap :"+list);
//         swap(list,idx1,idx2);
//         // Collections.swap(list,idx1,idx2);
//         System.out.println("after swap :"+list);
//     }
// }