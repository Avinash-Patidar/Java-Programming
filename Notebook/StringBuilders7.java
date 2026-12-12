//output

// public class StringBuilders7{
//     public static void main(String args[]){
//         StringBuilder sb=new StringBuilder("avinash patidar");

//         // System.out.println(sb);

//         // for(int i=0;i<sb.length();i++)
//         // {
//         //     System.out.print(sb.charAt(i)+" ");
//         // }
//         // System.out.println();

//         // String str=sb.toString();
//         // char arr[]=str.toCharArray();
//         // for(char ch : arr)
//         // {
//         //     System.out.print(ch+" ");
//         // }
//         // System.out.println();
//     }
// }

// input

// import java.util.*;
// public class StringBuilders7{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         StringBuilder sb=new StringBuilder("");
        
//         // String str;
//         // System.out.print("enter a string:");
//         // str=sc.nextLine();

//         // char ch;
//         // System.out.print("enter a character :");
//         // ch=sc.nextLine().charAt(0);
        
//         // char arr[]={'a','b','c','d','e'};
//         // char arr[]=new char[]{'a','b','c','d','e'};

//         // char arr[]=new char[5];
//         // for(int i=0;i<arr.length;i++)
//         // {
//         //     System.out.print("enter the value of arr["+i+"] :");
//         //     arr[i]=sc.nextLine().charAt(0);
//         // }

//         sb.append(ch);

//         System.out.println("StringBuilder is :"+sb);
//     }
// }

//StringBuilder as a function parameter

// public class StringBuilders7{
//     public static void main(String args[]){
//         StringBuilder sb=new StringBuilder("hello");

//         System.out.println("before calling :"+sb);//hello

//         changeStringBuilder(sb);

//         System.out.println("after calling :"+sb);//yello
//     }

//     public static void changeStringBuilder(StringBuilder sb)
//     {
//         System.out.println(sb);//hello
//         sb.setCharAt(0,'y');
//         System.out.println(sb);//yello
//     }
// }