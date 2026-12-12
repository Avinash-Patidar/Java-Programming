// //tiling problem

// public class Recursion6{
//     public static int tilingProblem(int n)
//     {
//      if(n==0||n==1){
//         return 1;
//      }
//      //vertical choice
//      int fnm1=tilingProblem(n-1);
//      //horizontal choice
//      int fnm2=tilingProblem(n-2);

//      int totalWays=fnm1+fnm2;
//      return totalWays;

//     //  return tilingProblem(n-1)+tilingProblem(n-2);
//     }

//     public static void main(String args[]){
//         int n=2;

//         int totalWays=tilingProblem(n);
//         System.out.println("total number of ways to tile the 2*"+n+" board is :"+totalWays);
//     }
// }