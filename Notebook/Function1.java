/*syntax :-
  //function declaration and definition

  access_modifier data_type function_name(parameters){
  //method body with return statement
  }

  //function calling
  function_name(arguments);
*/ 

//normal function

// public class Function1{
//     public static void main(String args[]){
//        printHello();
//        return;//optional or by default
//     }

//     public static void printHello()
//     {
//       System.out.println("hi avinash welcome!!");
//       return;
//     }
// }

//call-by-value

// import java.util.*;
// public class Function1{
//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.println("enter two numbers :");
//       int a=sc.nextInt();
//       int b=sc.nextInt();

//       int addition=sum(a,b);
//       System.out.println("sum is = "+addition);
//     }

//     public static int sum(int a,int b)
//     {
//       int $sum=a+b;
//       return $sum;
//     }
// }

// import java.util.*;
// public class Function1{
//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.println("enter two numbers :");
//       int a=sc.nextInt();
//       int b=sc.nextInt();
//       System.out.println("before swapping the value of a= "+a+" and b= "+b);
      
//       swap(a,b);//in call-by-value we only pass the copy of original variable,not the original variable

//       System.out.println("after calling the value of a= "+a+" and b= "+b);
//     }

//     public static void swap(int a,int b)
//     {
//         int temp=a;
//         a=b;
//         b=temp;

//     //  a=a+b;
//     //  b=a-b;
//     //  a=a-b;

//      System.out.println("after swapping the value of a= "+a+" and b= "+b);
//     }
// }

// import java.util.*;
// public class Function1{

//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.println("enter the number :");
//       int a=sc.nextInt();

//       System.out.println("before calling the value of a is="+a);//10
//       changeA(a);
//       System.out.println("after calling the value of a is="+a);//10
//     }

//     public static void changeA(int a)
//     {
//       System.out.println("a is before updation="+a);//10
//       a=20;
//       System.out.println("a is after updation="+a);//20
//     }
// }