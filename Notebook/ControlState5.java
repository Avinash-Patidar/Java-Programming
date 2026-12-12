//loops

import java.util.*;

// public class ControlState5{
//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.println("enter a number :");
//       int n=sc.nextInt();

//       int i=1;
//       while(i<=n)
//       {
//         System.out.print(i+" ");
//         i++;
//       }
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.println("enter a number :");
//       int n=sc.nextInt();
//       int sum=0;

//       int i=1;
//       while(i<=n)
//       {
//         sum+=i;
//         i++;
//       }
//       System.out.println("sum :"+sum);
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.println("enter a number :");
//       int n=sc.nextInt();
//       int fact=1;

//       int i=1;
//       while(i<=n)
//       {
//         fact=fact*i;
//         i++;
//       }
//       System.out.println("factorial of "+n+" is = "+fact);
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter a number :");
//        int number=sc.nextInt();
//        int fact=1;

//        for(int i=1;i<=number;i++){
//           fact=fact*i;
//        }
//        System.out.println("factorial of "+number+" is ="+fact);
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter dimention of square pattern:(n*n)");
//         int n=sc.nextInt();

//         for(int i=0;i<n;i++){
//             for(int j=0;j<n;j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number :");
//         int number=sc.nextInt();

//         while(number>0)
//         {
//             int lastDigit=number%10;
//             number=number/10;
//             System.out.print(lastDigit);
//         }
//       System.out.println();
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number :");
//         int number=sc.nextInt();
//         int rev=0;

//         while(number>0)
//         {
//             int lastDigit=number%10;
//             number=number/10;
//             rev=(rev*10)+lastDigit;
//         }
//         number=rev;
//         System.out.println("reversed number :"+number);
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//           int i=1;
//           do
//           {
//             System.out.println("prince V...");
//             i++;
//           }while(i<=10);
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//           Scanner sc=new Scanner(System.in);

//           int choice;
//           do
//           {
//             System.out.println("1. say hi...");
//             System.out.println("2. exit");
//             System.out.println("enter choice :");
//             choice=sc.nextInt();

//             System.out.print(">>>>>>>> output <<<<<<<<<<<\n");
//             if(choice==1){
//                System.out.println("hi..."); 
//             }
//             else if(choice!=2){
//                System.out.println("wait for reach at the end point..."); 
//             }
//             else{
//                System.out.println("you reached your destination!!"); 
//             }
//           }while(choice!=2);
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number(number>1) :");
//         int number=sc.nextInt();
//         boolean isPrime=true;

//         for(int i=2;i*i<=number;i++){
//             if(number%i==0){
//                 isPrime=false;
//                 break;
//             }
//         }
//         if(isPrime==true){
//             System.out.println(number+" is prime number!!");
//         }
//         else{
//             System.out.println(number+" is composite number!!");
//         }
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number(number>1) :");
//         int number=sc.nextInt();

//         // double square_root=Math.sqrt(number);
//         // System.out.println(square_root);

//         boolean isPrime=true;

//         for(int i=2;i<=(int)(Math.sqrt(number));i++){
//             if(number%i==0){
//                 isPrime=false;
//                 break;
//             }
//         }
//         if(isPrime==true){
//             System.out.println(number+" is prime number!!");
//         }
//         else{
//             System.out.println(number+" is composite number!!");
//         }
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number(number>1) :");
//         int number=sc.nextInt();
//         boolean isPrime=true;

//         for(int i=2;i<=number-1;i++){
//             if(number%i==0){
//                 isPrime=false;
//                 break;
//             }
//         }
//         if(isPrime==true){
//             System.out.println(number+" is prime number!!");
//         }
//         else{
//             System.out.println(number+" is composite number!!");
//         }
//     }
// }

// public class ControlState5{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number(number>1) :");
//         int number=sc.nextInt();
//         int i;

//         for(i=2;i<=number;i++){
//             if(number%i==0){
//                 break;
//             }
//         }
//         if(i==number){
//             System.out.println(number+" is prime number!!");
//         }
//         else{
//             System.out.println(number+" is composite number!!");
//         }
//     }
// }

