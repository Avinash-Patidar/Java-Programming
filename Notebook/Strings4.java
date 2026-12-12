//implement the String class method called substring()

// public class Strings4{
//     public static void main(String args[]){
//         String str1="avinash from india";

//         String substr=substring(str1,0,7);
//         System.out.println("substring is:"+substr);
//     } 

//     public static String substring(String str1,int start_idx,int end_idx)
//     {
//       String substr="";
//       for(int i=start_idx;i<end_idx;i++)
//       {
//         substr=substr+str1.charAt(i);
//       }
//       return substr;
//     }
// }

//check if a given String is palindrome or not

// import java.util.*;
// public class Strings4{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         String str1;
//         System.out.print("enter a string :");
//         str1=sc.nextLine();

//         boolean result=isPalindrome(str1);
//         if(result){
//             System.out.println(str1+" is palindrome!!");
//         }
//         else{
//             System.out.println(str1+" is not palindrome!!");
//         }
//     }

//     // public static boolean isPalindrome(String str1)
//     // {
//     //     int n=str1.length();
//     //     for(int i=0;i<n/2;i++)
//     //     {
//     //         if(str1.charAt(i)!=str1.charAt(n-i-1)){
//     //           return false;
//     //         }
//     //     }
//     //     return true;
//     // }

//     // public static boolean isPalindrome(String str1)
//     // {
//     //     int n=str1.length();
//     //     int start=0;int end=n-1;
//     //     while(start<end)
//     //     {
//     //         if(str1.charAt(start)!=str1.charAt(end)){
//     //            return false;
//     //         }
//     //         start++;
//     //         end--;
//     //     }
//     //     return true;
//     // }

//     // public static boolean isPalindrome(String str1)
//     // {
//     //     String empty="";
//     //     for(int i=str1.length()-1;i>=0;i--)
//     //     {
//     //       empty=empty+str1.charAt(i);
//     //     }
//     //     if(str1.equals(empty)){
//     //         return true;
//     //     }
//     //     else{
//     //         return false;
//     //     }
//     // }
// }