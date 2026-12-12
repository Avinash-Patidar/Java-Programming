//remove duplicates from a given String

// public class Recursion7{
//     public static void removeDuplicate(String str,int idx,StringBuilder newStr,boolean map[])
//     {
//         if(idx==str.length()){
//             System.out.println(newStr);
//             return;
//         }

//         char currentChar=str.charAt(idx);

//         if(map[currentChar-'a']==true){
//           //duplicate character
//           removeDuplicate(str,idx+1,newStr,map);
//         }
//         else{
//             map[currentChar-'a']=true;
//             newStr.append(currentChar);
//             removeDuplicate(str,idx+1,newStr,map);
//         }
//     }

//     public static void main(String args[]){
//         String str="apnnacollege";
//         StringBuilder newStr=new StringBuilder("");

//         boolean map[]=new boolean[26];
//         removeDuplicate(str,0,newStr,map);
//     }
// }

// public class Recursion7{
//     public static void main(String args[]){
//         String str="apnnacollege";
//         String newStr="";

//         for(int i=0;i<str.length();i++)
//         {
//             if(newStr.indexOf(str.charAt(i))==-1){
//                 newStr=newStr+str.charAt(i);
//             }
//         }

//         System.out.println("new String :"+newStr);
//     }
// }

// public class Recursion7{
//     public static void main(String args[]){
//         String str="apnnacollege";
//         StringBuilder newStr=new StringBuilder("");
//         boolean map[]=new boolean[26];

//         for(int i=0;i<str.length();i++)
//         {
//           char currentChar=str.charAt(i);
//           if(map[currentChar-'a']==false)
//           {
//             map[currentChar-'a']=true;
//             newStr.append(currentChar);
//           }
//         }

//         System.out.println("new String :"+newStr);
//     }
// }

// public class Recursion7{
//     public static void main(String args[]){
//         String str="apnnacollege";
//         StringBuilder newStr=new StringBuilder("");
//         int map[]=new int[26];

//         for(int i=0;i<str.length();i++)
//         {
//           char currentChar=str.charAt(i);
//           if(map[currentChar-'a']==0)
//           {
//             map[currentChar-'a']++;
//             newStr.append(currentChar);
//           }
//         }

//         System.out.println("new String :"+newStr);
//     }
// }

//count the number of each characters in a given String(contains either lowercase or uppercase letters)

// public class Recursion7{
//     public static void main(String args[]){
//         String str="aabcdeefghiijklmnoopqrstuuvwxyz";
//         int map[]=new int[26];

//         for(int i=0;i<str.length();i++)
//         {
//          char currentChar=str.charAt(i);
//          map[currentChar-'a']++;
//         }

//         for(char ch='a';ch<='z';ch++)
//         {
//             System.out.println(ch+" occurs "+map[ch-'a']+" times");
//         }
//         System.out.println();
//     }
// }