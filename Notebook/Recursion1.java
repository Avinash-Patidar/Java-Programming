//recursive function(base case,kaam,inner function call)-->bottom to top

// public class Recursion1{
//     public static void printHello(int count)
//     {
//      if(count==0){
//         return;
//      }
//      System.out.println("hello");
//      printHello(count-1);
//     }

//     public static void main(String args[]){
//         int count=5;
//         printHello(5);
//     }
// }

//recursive function(base case,inner function call,kaam)-->top to bottom, work done during backtracking

// public class Recursion1{
//     public static void printHello(int count)
//     {
//      if(count==0){
//         return;
//      }
//      printHello(count-1);
//      System.out.println("avinash");
//     }

//     public static void main(String args[]){
//         int count=5;
//         printHello(5);
//     }
// }

//print n to 1 natural numbers

// public class Recursion1{
//     public static void printNum(int n)
//     {
//       if(n==0){
//         return;
//       }
//       System.out.print(n+" ");
//       printNum(n-1);
//     }

//     public static void main(String args[]){
//         int n=100;
//         printNum(n);
//     }
// }

//print 1 to n natural numbers

// public class Recursion1{
//     public static void printNum(int n)
//     {
//       if(n==0){
//         return;
//       }
//       printNum(n-1);
//       System.out.print(n+" ");
//     }

//     public static void main(String args[]){
//         int n=100;
//         printNum(n);
//     }
// }