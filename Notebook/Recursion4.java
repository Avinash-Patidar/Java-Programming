//print x to the power n

// public class Recursion4{
//     public static int pow(int x,int n)
//     {
//         if(n==0){
//             return 1;
//         }

//         return pow(x,n-1)*x;
//     }

//     public static void main(String args[]){
//         int x=2;
//         int n=5;

//         int result=pow(x,n);
//         System.out.println(x+"^"+n+" will be :"+result);
//     }
// }

// public class Recursion4{
//     public static int pow(int x,int n)
//     {
//       if(n==0){
//         return 1;
//       }

//       int halfPower=pow(x,n/2);
//       int halfPowerSq=halfPower*halfPower;

//       if((n%2)!=0){
//         halfPowerSq=halfPowerSq*x;
//       }

//       return halfPowerSq;
//     }

//     public static void main(String args[]){
//         int x=3;
//         int n=5;

//         int result=pow(x,n);
//         System.out.println(x+"^"+n+" will be :"+result);
//     }
// }