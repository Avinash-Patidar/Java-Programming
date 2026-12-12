//pyramid pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();

//        for(int i=0;i<n;i++)
//        {
//          for(int space=0;space<(n-i-1);space++){
//            System.out.print(" ");
//          }

//          for(int j=0;j<(i+1);j++){
//             System.out.print(j+1);
//          }

//          for(int k=i;k>0;k--){
//             System.out.print(k);
//          }
//          System.out.println();
//        }
//     }
// }

//palindromic pyramid pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();
        
//         for(int i=0;i<n;i++)
//         {
//             for(int space=0;space<(n-i-1);space++){
//                 System.out.print(" ");
//             }

//             for(int j=(i+1);j>0;j--){
//                 System.out.print(j);
//             }

//             for(int k=0;k<i;k++){
//                 System.out.print(k+2);
//             }
//             System.out.println();
//         }
//     }
// }

//diamond pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();
//         //top
//         for(int i=0;i<n;i++)
//         {
//             for(int space=0;space<(n-i-1);space++){
//                 System.out.print(" ");
//             }

//             for(int j=0;j<(2*i+1);j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         //bottom
//         for(int i=(n-1);i>=0;i--)
//         {
//             for(int space=0;space<(n-i-1);space++){
//                 System.out.print(" ");
//             }

//             for(int j=0;j<(2*i+1);j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

//hollow diamond pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();
//         //top
//         for(int i=0;i<n;i++)
//         {
//            for(int space1=0;space1<(n-i-1);space1++){
//             System.out.print(" ");
//            }
//            System.out.print("*");

//            if(i!=0){
//             for(int space2=0;space2<(2*i-1);space2++){
//              System.out.print(" ");
//             }
//             System.out.print("*");
//            }
//            System.out.println();
//         }
//         //bottom
//         for(int i=(n-2);i>=0;i--)
//         {
//            for(int space1=0;space1<(n-i-1);space1++){
//             System.out.print(" ");
//            }
//            System.out.print("*");

//            if(i!=0){
//             for(int space2=0;space2<(2*i-1);space2++){
//              System.out.print(" ");
//             }
//             System.out.print("*");
//            }
//            System.out.println();
//         }
//     }
// }

// butterfly pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();
//         //top
//         for(int i=0;i<n;i++)
//         {
//             for(int j=0;j<(i+1);j++){
//                 System.out.print("*");
//             }

//             for(int space=0;space<(2*(n-i-1));space++){
//                 System.out.print(" ");
//             }

//             for(int k=0;k<(i+1);k++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         //bottom
//         for(int i=(n-1);i>=0;i--)
//         {
//             for(int j=0;j<(i+1);j++){
//                 System.out.print("*");
//             }

//             for(int space=0;space<(2*(n-i-1));space++){
//                 System.out.print(" ");
//             }

//             for(int k=0;k<(i+1);k++){
//                 System.out.print("*");
//             }
//             System.out.println();       
//         }
//     }
// }

//rhombus pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();

//         for(int i=0;i<n;i++)
//         {
//           for(int space=0;space<(n-i-1);space++){
//             System.out.print(" ");
//           }

//           for(int j=0;j<n;j++){
//             System.out.print("*");
//           }
//           System.out.println();
//         }
//     }
// }

//hollow rhombus pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();

//         for(int i=0;i<n;i++)
//         {
//           for(int space=0;space<(n-i-1);space++){
//             System.out.print(" ");
//           }

//           for(int j=0;j<n;j++){
//             if(i==0||i==(n-1)||j==0||j==(n-1)){
//                 System.out.print("*");
//             }
//             else{
//                 System.out.print(" ");
//             }
//           }
//           System.out.println();
//         }
//     }
// }

//rectangular pattern and hollow rectangular pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the dimension(m*n) :");
//         int m=sc.nextInt();
//         int n=sc.nextInt();

//         for(int i=0;i<m;i++)
//         {
//             for(int j=0;j<n;j++)
//             {
//                 if(i==0||i==(m-1)||j==0||j==(n-1)){
//                     System.out.print("*");
//                 }
//                 else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

//0-1 triangle pattern

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();
        
//         for(int i=0;i<n;i++)
//         {
//             for(int j=0;j<=i;j++)
//             {
//               if((i+j)%2==0){
//                 System.out.print("1");
//               }
//               else{
//                 System.out.print("0");
//               }
//             }
//             System.out.println();
//         }
//     }
// }

//pascal's triangle

// import java.util.*;
// public class Pattern1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("enter the value of n :");
//         int n=sc.nextInt();

//         for(int i=0;i<n;i++)
//         {
//             for(int space=0;space<(n-i-1);space++){
//                 System.out.print(" ");
//             }

//             for(int j=0;j<=i;j++){
//               long iCj=(factorial(i)/(factorial(j)*factorial(i-j)));
//               System.out.print(iCj+" ");
//             }
//             System.out.println();
//         }
//     }

//     public static long factorial(int num)
//     {
//      long fact=1;
//      for(int i=1;i<=num;i++)
//      {
//         fact=fact*i;
//      }
//      return fact;
//     }
// }