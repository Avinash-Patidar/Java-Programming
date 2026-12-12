//String in java are immutable, that gives unefficient time and space complexity, when we use += over it inside loop

// public class StringBuilders6{
//     public static void main(String args[]){
//           String str="";

//           for(char ch='a';ch<='z';ch++)
//           {
//             str=str+ch;
//           }
//         System.out.println(str);
//     }
// }

//StringBuilder in java are mutable, that gives efficient time and space complexity, gives better performance when we want to modify a String

// public class StringBuilders6{
//     public static void main(String args[]){
//           StringBuilder sb=new StringBuilder("");

//           for(char ch='a';ch<='z';ch++)
//           {
//             sb.append(ch);
//           }
//         System.out.println(sb);
//         System.out.println(sb.length());//26
//         System.out.println(sb.capacity());//34
//     }
// }