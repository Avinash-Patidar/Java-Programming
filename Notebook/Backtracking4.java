//grid ways(by using recursion and backtracking)

// public class Backtracking4{
//     public static int gridWays(int i,int j,int m,int n)
//     {
//         if(i==(m-1)&&j==(n-1)){
//             return 1;
//         }

//         if(i==m || j==n){
//             return 0;
//         }

//         //right move
//         int way1=gridWays(i,j+1,m,n);

//         //bottom move
//         int way2=gridWays(i+1,j,m,n);

//         int totalWays=way1+way2;

//         return totalWays;
//     }

//     public static void main(String args[]){
//         int m=3,n=5;
//         int totalWays=gridWays(0,0,m,n);

//         System.out.println("total ways to reach from (0,0) to ("+(m-1)+","+(n-1)+") :"+totalWays);
//     }
// }

//grid ways(by using P&C logic)

// public class Backtracking4{
//     public static int factorial(int n)
//     {
//         int fact=1;
//         for(int i=1;i<=n;i++)
//         {
//             fact=fact*i;
//         }
//         return fact;
//     }

//     public static int nCr(int n,int r)
//     {
//         int fact_n=factorial(n);
//         int fact_r=factorial(r);
//         int fact_nmr=factorial(n-r);

//         return (fact_n/(fact_r*fact_nmr));

//         // return (factorial(n)/(factorial(r)*factorial(n-r)));
//     }

//     public static int gridWays(int m,int n)
//     {
//       return nCr(m+n-2,m-1);
//     //   return nCr(m+n-2,n-1);
//     }

//     public static void main(String args[]){
//         int m=3,n=5;
//         int totalWays=gridWays(m,n);

//         System.out.println("total ways to reach from (0,0) to ("+(m-1)+","+(n-1)+") :"+totalWays);
//     }
// }

// public class Backtracking4{
//     public static int nCr(int n,int r)
//     {
//         if(r>n-r){//nCr=nCn-r
//             r=n-r;
//         }

//         int fact=1;
//         for(int i=1;i<=r;i++)
//         {
//             fact=fact*(n-r+i)/i;
//         }
//         return fact;
//     }

//     public static int gridWays(int m,int n)
//     {
//       return nCr(m+n-2,m-1);
//     //   return nCr(m+n-2,n-1);
//     }

//     public static void main(String args[]){
//         int m=3,n=3;
//         int totalWays=gridWays(m,n);

//         System.out.println("total ways to reach from (0,0) to ("+(m-1)+","+(n-1)+") :"+totalWays);
//     }
// }