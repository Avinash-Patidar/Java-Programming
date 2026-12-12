//multi-dimentional ArrayList(2-D ArrayList) :-
// Syntax  :- 
//          ArrayList<ArrayList<data_type>> list_name;
//          ArrayList<ArrayList<data_type>> list_name=new ArrayList<>();

// import java.util.ArrayList;

// public class ArrayList8{
//     public static void main(String args[]){
//         ArrayList<ArrayList<String>> mainList=new ArrayList<>();

//         ArrayList<String> list1=new ArrayList<>();
//         ArrayList<String> list2=new ArrayList<>();
//         ArrayList<String> list3=new ArrayList<>();

//         mainList.add(list1);
//         mainList.add(list2);
//         mainList.add(list3);

//         mainList.get(0).add("apple");
//         mainList.get(0).add("banana");
//         mainList.get(0).add("mango");
//         mainList.get(0).add("pineapple");

//         mainList.get(1).add("orange");
//         mainList.get(1).add("papaya");
//         mainList.get(1).add("grapes");
//         mainList.get(1).add("narangi");

//         mainList.get(2).add("lemon");
//         mainList.get(2).add("tomato");
//         mainList.get(2).add("potato");
//         mainList.get(2).add("cherry");

//         for(int i=0;i<mainList.size();i++)
//         {
//             for(int j=0;j<mainList.get(i).size();j++)
//             {
//                 System.out.print(mainList.get(i).get(j)+"\t");
//             }
//             System.out.println();
//         }
//     }
// }

// import java.util.ArrayList;

// public class ArrayList8{
//     public static void main(String args[]){
//         ArrayList<ArrayList<String>> mainList=new ArrayList<>();

//         ArrayList<String> list1=new ArrayList<>();
//         list1.add("apple");
//         list1.add("banana");
//         list1.add("mango");
//         list1.add("pineapple");
//         ArrayList<String> list2=new ArrayList<>();
//         list2.add("orange");
//         list2.add("cherry");
//         list2.add("lemon");
//         list2.add("grapes");
//         ArrayList<String> list3=new ArrayList<>();
//         list3.add("papaya");
//         list3.add("tomato");
//         list3.add("narangi");
//         list3.add("potato");
        
//         mainList.add(list1);
//         mainList.add(list2);
//         mainList.add(list3);

//         for(int i=0;i<mainList.size();i++)
//         {
//             for(int j=0;j<mainList.get(i).size();j++)
//             {
//                 System.out.print(mainList.get(i).get(j)+"\t");
//             }
//             System.out.println();
//         }

//         // for(int i=0;i<mainList.size();i++)
//         // {
//         //     ArrayList<String> currRow=mainList.get(i);
//         //     for(int j=0;j<currRow.size();j++)
//         //     {
//         //         System.out.print(currRow.get(j)+"\t");
//         //     }
//         //     System.out.println();
//         // }
//    }
// }

// import java.util.ArrayList;

// public class ArrayList8{
//     public static void main(String args[]){
//         ArrayList<ArrayList<String>> mainList=new ArrayList<>();

//         // ArrayList<String> list1=new ArrayList<>();
//         // ArrayList<String> list2=new ArrayList<>();
//         // ArrayList<String> list3=new ArrayList<>();

//         // mainList.add(list1);
//         // mainList.add(list2);
//         // mainList.add(list3);

//         for(int i=0;i<3;i++)
//         {
//             mainList.add(new ArrayList<>());
//         }

//         mainList.get(0).add("apple");
//         mainList.get(0).add("banana");
//         mainList.get(0).add("mango");
//         mainList.get(0).add("pineapple");

//         mainList.get(1).add("orange");
//         mainList.get(1).add("papaya");
//         mainList.get(1).add("grapes");
//         mainList.get(1).add("narangi");

//         mainList.get(2).add("lemon");
//         mainList.get(2).add("tomato");
//         mainList.get(2).add("potato");
//         mainList.get(2).add("cherry");

//         for(int i=0;i<mainList.size();i++)
//         {
//             for(int j=0;j<mainList.get(i).size();j++)
//             {
//                 System.out.print(mainList.get(i).get(j)+"\t");
//             }
//             System.out.println();
//         }
//     }
// }

// import java.util.ArrayList;

// public class ArrayList8{
//     public static void main(String args[]){
//         ArrayList<ArrayList<String>> mainList=new ArrayList<>();

//         ArrayList<String> list1=new ArrayList<>();
//         ArrayList<String> list2=new ArrayList<>();
//         ArrayList<String> list3=new ArrayList<>();

//         mainList.add(list1);
//         mainList.add(list2);
//         mainList.add(list3);

//         mainList.get(0).add("apple");
//         mainList.get(0).add("banana");
//         mainList.get(0).add("mango");
//         mainList.get(0).add("pineapple");

//         mainList.get(1).add("orange");
//         mainList.get(1).add("papaya");
//         mainList.get(1).add("grapes");
//         // mainList.get(1).add("narangi");

//         mainList.get(2).add("lemon");
//         mainList.get(2).add("tomato");
//         // mainList.get(2).add("potato");
//         // mainList.get(2).add("cherry");

//         for(int i=0;i<mainList.size();i++)
//         {
//             for(int j=0;j<mainList.get(i).size();j++)
//             {
//                 System.out.print(mainList.get(i).get(j)+"\t");
//             }
//             System.out.println();
//         }
//     }
// }