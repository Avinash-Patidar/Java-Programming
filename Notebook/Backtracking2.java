//find all subsets of a given String

// public class Backtracking2{
//     public static void findSubsets(String str,String subSet,int i)
//     {
//       if(i==str.length()){
//         if(subSet.length()==0){
//             System.out.println("null");
//         }
//         else{
//             System.out.println(subSet);
//         }
//         return;
//       }
//       //yes choice
//       findSubsets(str,subSet+str.charAt(i),i+1);

//       //no choice(backtracking)
//       findSubsets(str,subSet,i+1);
//     }

//     public static void main(String args[]){
//         String str="abc";
//         String subSet="";
//         findSubsets(str,subSet,0);
//     }
// }

// public class Backtracking2{
//     public static void findSubsets(String str,StringBuilder subSet,int i)
//     {
//       if(i==str.length()){
//         if(subSet.length()==0){
//             System.out.println("null");
//         }
//         else{
//             System.out.println(subSet);
//         }
//         return;
//       }
//       //yes choice
//       findSubsets(str,subSet.append(str.charAt(i)),i+1);
//       //backtracking
//       subSet.deleteCharAt(subSet.length()-1);
//       //no choice
//       findSubsets(str,subSet,i+1);
//     }

//     public static void main(String args[]){
//         String str="abc";
//         StringBuilder subSet=new StringBuilder("");
//         findSubsets(str,subSet,0);
//     }
// }