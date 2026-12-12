//factorial of a given number

// import java.util.*;
// public class Function2{
//     public static void main(String args[]){
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter a number(number>0) :");
//        int num=sc.nextInt();

//        factorial(num);
//     }

//     public static void factorial(int num)
//     {
//       int fact=1;
//       for(int i=1;i<=num;i++){
//         fact=fact*i;
//       }
//       System.out.println("factorial of "+num+" is="+fact);
//     }
// }

// //value of nCr(binomial coefficient)

// import java.util.*;
// public class Function2{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter the value of n and r respectively:");
//         int n=sc.nextInt();
//         int r=sc.nextInt();

//         int result=nCr(n,r);
//         System.out.println("the value of nCr(for n="+n+" and r="+r+" )is ="+result);
//     }

//     public static int factorial(int num)
//     {
//       int fact=1;
//       for(int i=1;i<=num;i++){
//         fact=fact*i;
//       }
//       return fact;
//     }

//     public static int nCr(int n,int r)
//     {
//         int fact_n=factorial(n);
//         int fact_r=factorial(r);
//         int fact_nmr=factorial(n-r);

//         return (fact_n/(fact_r*fact_nmr));
//     }
// }
