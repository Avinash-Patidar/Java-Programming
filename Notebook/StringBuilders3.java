//convert first letter of each word of a string to uppercase

// import java.util.*;
// public class StringBuilders3{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         String str;
//         System.out.print("enter a string :");
//         str=sc.nextLine();
//         str=str.trim();
//         String result=capitalizeFLetter(str);
//         System.out.println("converted string :"+result);
//     }

//     public static String capitalizeFLetter(String str)
//     {
//       StringBuilder sb=new StringBuilder("");

//       char ch=str.charAt(0);
//       ch=Character.toUpperCase(ch);
//       sb.append(ch);

//       for(int i=1;i<str.length();i++)
//       {
//         if(str.charAt(i)==' '&&i<str.length()-1){
//             sb.append(str.charAt(i));
//             i++;
//             sb.append(Character.toUpperCase(str.charAt(i)));
//         }
//         else{
//             sb.append(str.charAt(i));
//         }
//       }
//       return sb.toString();
//     }
// }