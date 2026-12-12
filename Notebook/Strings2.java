//output

// public class Strings2{
//     public static void main(String args[]){
//         // String str1="hello";
//         // System.out.println("our string :"+str1);

//         // System.out.println(str1.charAt(0));
//         // System.out.println(str1.charAt(1));
//         // System.out.println(str1.charAt(2));
//         // System.out.println(str1.charAt(3));
//         // System.out.println(str1.charAt(4));

//         // System.out.println("string length :"+str1.length());

//         // for(int i=0;i<str1.length();i++)
//         // {
//         //     System.out.print(str1.charAt(i)+" ");
//         // }
//         // System.out.println();

//         // char arr[]={'h','e','l','l','o'};
//         // System.out.println(arr);

//         // String str1="hello";

//         // char arr[]=str1.toCharArray();
//         // System.out.println(arr);
//         // System.out.println(str1.toCharArray());
//         // System.out.println(arr[4]);
//         // System.out.println(str1.toCharArray()[4]);
//         // System.out.println(arr.length);
//         // System.out.println(str1.toCharArray().length);

//         // String str1="hello";

//         // for(char ch : str1.toCharArray())
//         // {
//         //     System.out.print(ch+" ");
//         // }
//         // System.out.println();
//     }
// }

//input

// import java.util.*;
// public class Strings2{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         String str1;
//         System.out.print("enter the string :");
//         // str1=sc.next();
//         str1=sc.nextLine();

//         System.out.println("our string :"+str1);
//     }
// }

//concatenation

// public class Strings2{
//     public static void main(String args[]){
//         String str1="avinash";
//         String str2="patidar";

//         String str3=str1+" "+str2;
//         System.out.println(str3);
//     }
// }

//immutable

// public class Strings2{
//     public static void main(String args[]){
//         String str1="java";
//         System.out.println(str1);
//         // String str2=str1;
//         // System.out.println(str2);

//         // if(str1==str2)
//         // {
//         //     System.out.println("both are contain same reference!!");
//         // }
//         // else{
//         //     System.out.println("both are not contain same reference!!");
//         // }

//         // str1="zava";
//         // str1=new String("zava");
//         // System.out.println(str1);

//         char arr[]=str1.toCharArray();
//         arr[0]='z';

//         str1=new String(arr);
//         System.out.println(str1);
//     }
// }