//string compression with StringBuilder

// import java.util.*;
// public class StringBuilders4{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         String str;
//         System.out.print("enter a string :");
//         str=sc.nextLine();

//         String result=compressString(str);
//         System.out.println("compressed string :"+result);
//     }

//     public static String compressString(String str)
//     {
//       StringBuilder sb=new StringBuilder("");

//       char ch=str.charAt(0);
//       int count=1;
//       sb.append(ch);

//       for(int i=1;i<str.length();i++)
//       {
//         if(ch!=str.charAt(i)){
//             if(count>1){
//                 sb.append(count);
//             }
//             ch=str.charAt(i);
//             count=1;
//             sb.append(ch);
//         }
//         else{
//             count++;
//         }
//       }
//       if(count>1){
//         sb.append(count);
//       }

//       return sb.toString();
//     }
// }

//string compression with String

// import java.util.*;
// public class StringBuilders4{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         String str;
//         System.out.print("enter a string :");
//         str=sc.nextLine();

//         String result=compressString(str);
//         System.out.println("compressed string :"+result);
//     }

//     public static String compressString(String str)
//     {
//         String newStr="";
//         for(int i=0;i<str.length();i++)
//         {
//             int count=1;
//             while(i<(str.length()-1)&&str.charAt(i)==str.charAt(i+1))
//             {
//                 count++;
//                 i++;
//             }
//             newStr=newStr+str.charAt(i);
//             if(count>1){
//                 newStr=newStr+count;
//             }
//         }
//       return newStr;
//    }
// }