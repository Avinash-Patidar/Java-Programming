//find all permutations of a given String

// public class Backtracking3{
//     public static void findPermutations(String str,String ans)
//     {
//      if(str.length()==0){
//         System.out.println(ans);
//         return;
//      }

//      for(int i=0;i<str.length();i++)
//      {
//         char current=str.charAt(i);
        
//         String newStr=str.substring(0,i)+str.substring(i+1);
//         findPermutations(newStr,ans+current);
//      }
//     }

//     public static void main(String args[]){
//         String str="abc";
//         String ans="";

//         findPermutations(str,ans);
//     }
// }

// public class Backtracking3{
//     public static void findPermutations(String str,StringBuilder ans)
//     {
//      if(str.length()==0){
//         System.out.println(ans);
//         return;
//      }

//      for(int i=0;i<str.length();i++)
//      {
//         char current=str.charAt(i);
        
//         String newStr=str.substring(0,i)+str.substring(i+1);
//         findPermutations(newStr,ans.append(current));
//         //backtracking
//         ans.deleteCharAt(ans.length()-1);
//      }
//     }

//     public static void main(String args[]){
//         String str="abc";
//         StringBuilder ans=new StringBuilder("");

//         findPermutations(str,ans);
//     }
// }