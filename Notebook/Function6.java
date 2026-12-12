//binary to decimal conversion

// import java.util.*;
// public class Function6{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter binary number :");
//         int binaryNo=sc.nextInt();

//         binaryToDecimal(binaryNo);
//     }

//     public static void binaryToDecimal(int n)
//     {
//      int binaryNumber=n;
//      int power=0;
//      int decimalNo=0;
//      while(n>0)
//      { 
//         int lastDigit=n%10;
//         n=n/10;
//         decimalNo=decimalNo+(lastDigit*(int)(Math.pow(2,power)));
//         power++;
//      }
//      System.out.println("the decimal form of "+binaryNumber+" is="+decimalNo);
//     }
// }

//decimal to binary conversion

// import java.util.*;
// public class Function6{
//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.println("enter decimal number :");
//       int decimalNo=sc.nextInt();

//       decimalToBinary(decimalNo);
//     }

//     public static void decimalToBinary(int n)
//     {
//         int binaryNumber=n;
//         int power=0;
//         int binaryNo=0;
//         while(n>0)
//         {
//             int rem=n%2;
//             n=n/2;
//             binaryNo=binaryNo+(rem*(int)(Math.pow(10,power)));
//             power++;
//         }
//         System.out.println("the binary form of "+binaryNumber+" is ="+binaryNo);
//     }
// }