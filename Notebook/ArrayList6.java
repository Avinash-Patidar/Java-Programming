//find the smallest and the largest element of a given list(of any type) :-

// import java.util.ArrayList;
// import java.util.Collections;

// public class ArrayList6{
//     public static void main(String args[]){
//         // ArrayList<Integer> list=new ArrayList<>();
//         // list.add(10);
//         // list.add(15);
//         // list.add(35);
//         // list.add(20);
//         // list.add(50);
 
//         // // Integer smallest=Collections.min(list);
//         // // Integer largest=Collections.max(list);

//         // System.out.println("smallest element in all :"+smallest);
//         // System.out.println("largest element in all :"+largest);

//         // ArrayList<String> list=new ArrayList<>();
//         // list.add("apple");
//         // list.add("banana");
//         // list.add("mango");
//         // list.add("pineapple");
//         // list.add("papaya");

//         // String smallest=Collections.min(list);
//         // String largest=Collections.max(list);

//         // System.out.println("smallest element in all :"+smallest);
//         // System.out.println("largest element in all :"+largest);
//     }
// }

// import java.util.ArrayList;
// import java.util.Collections;

// public class ArrayList6{
//     public static void main(String args[]){
//         // ArrayList<Integer> list=new ArrayList<>();
//         // list.add(10);
//         // list.add(15);
//         // list.add(35);
//         // list.add(20);
//         // list.add(50);
        
//         // ArrayList<Float> list=new ArrayList<>();
//         // list.add(1.0f);
//         // list.add(-1.5f);
//         // list.add(3.5f);
//         // list.add(20.5f);
//         // list.add(50.5f);
        
//         // ArrayList<String> list=new ArrayList<>();
//         // list.add("apple");
//         // list.add("mango");
//         // list.add("banana");
//         // list.add("cherry");
//         // list.add("papaya");
        
//         // ArrayList<Character> list=new ArrayList<>();
//         // list.add('a');
//         // list.add('e');
//         // list.add('i');
//         // list.add('z');
//         // list.add('u');

//         // ArrayList<Boolean> list=new ArrayList<>();
//         // list.add(true);
//         // list.add(false);
//         // list.add(true);
//         // list.add(false);
//         // list.add(true);

//         // //way-1
//         // Collections.sort(list);
//         // System.out.println("smallest element in all :"+list.get(0));
//         // System.out.println("largest element in all :"+list.get(list.size()-1));

//         //way-2
//         // Integer smallest=list.get(0);
//         // for(int i=0;i<list.size();i++)
//         // {
//         //     if(list.get(i)<smallest){
//         //         smallest=list.get(i);
//         //     }
//         // }

//         // Integer largest=list.get(0);
//         // for(int i=0;i<list.size();i++)
//         // {
//         //     if(list.get(i)>largest){
//         //         largest=list.get(i);
//         //     }
//         // }
//         // System.out.println("smallest element in all :"+smallest);
//         // System.out.println("largest element in all :"+largest);
        
//         // //way-3
//         // int smallest=Integer.MAX_VALUE;
//         // // float smallest=smallestI;
//         // // char smallest=(char)smallestI;
//         // for(int i=0;i<list.size();i++)
//         // {
//         //     // if(smallest>list.get(i)){
//         //     //     smallest=list.get(i);
//         //     // }
//         //     smallest=Math.min(smallest,list.get(i));
//         // }

//         // int largest=Integer.MIN_VALUE;
//         // // float largest=largestI;
//         // // char largest=(char)largestI;
//         // for(int i=0;i<list.size();i++)
//         // {
//         //     // if(largest<list.get(i)){
//         //     //     largest=list.get(i);
//         //     // }
//         //     largest=Math.max(largest,list.get(i));
//         // }
//         // System.out.println("smallest element in all :"+(char)smallest);
//         // System.out.println("largest element in all :"+(char)largest);
//     }
// }

// import java.util.ArrayList;
// import java.util.Collections;

// public class ArrayList6{
//     public static void main(String args[]){        
//         ArrayList<String> list=new ArrayList<>();
//         list.add("apple");
//         list.add("mango");
//         list.add("banana");
//         list.add("cherry");
//         list.add("papaya");

//         // String str1="apple";
//         // String str2="apple";
//         // boolean result=str1.equals(str2);
//         // System.out.println(result);
//         // int result=str1.compareTo(str2);
//         // System.out.println(result);

//         String smallest=list.get(0);
//         for(int i=0;i<list.size();i++)
//         {
//             if(list.get(i).compareTo(smallest)<0)
//             {
//                 smallest=list.get(i);
//             }
//         }

//         String largest=list.get(0);
//         for(int i=0;i<list.size();i++)
//         {
//             if(list.get(i).compareTo(largest)>0)
//             {
//                 largest=list.get(i);
//             }
//         }
//         System.out.println("smallest element in all :"+smallest);
//         System.out.println("largest element in all :"+largest);
//     }
// }