// //friends problem

// public class Recursion8{
//     public static int friendsProblem(int n)
//     {
//         if(n==1||n==2){
//             return n;
//         }

//         //single choice
//         int fnm1=friendsProblem(n-1);
//         //pair choice
//         int fnm2=friendsProblem(n-2);
//         int pairWays=(n-1)*fnm2;

//         int totalWays=fnm1+pairWays;
//         return totalWays;

//         // return friendsProblem(n-1)+(n-1)*friendsProblem(n-2);
//     }

//     public static void main(String args[]){
//         int n=8;

//         int totalWays=friendsProblem(n);
//         System.out.println("total ways to place "+n+ " friends is :"+totalWays);
//     }
// }