// //fast exponentiation or binary exponentiation, calculate x^n

// public class BitManipulation6{
//     public static int fastExpo(int x,int n)
//     {
//         int ans=1;
//         while(n>0)
//         {
//             if((n&1)==1){
//                ans=ans*x;  
//             }
//             x=x*x;
//             n=n>>1;
//         }
//        return ans;
//     }

//     public static void main(String args[]){
//         int x=3,n=5;

//         int result=fastExpo(x,n);
//         System.out.println(x+"^"+n+" will be :"+result);
//     }
// }

//and

// import java.util.*;
// public class BitManipulation6{
//     // public static void main(String args[]){
//     //     int x=3,n=5;
//     //     double result=Math.pow(x,n);

//     //     System.out.println(x+"^"+n+" will be :"+result);
//     // }
    
//     public static void pow(int x,int n)
//     {
//         if(n==0){
//             return;
//         }
//         ans=ans*x;
//         pow(x,n-1);
//     }
    
//     static int ans=1;
//     public static void main(String args[]){
//         int x=3,n=5;
//         pow(x,n);
//         System.out.println(x+"^"+n+" will be :"+ans);
//     }
// }

//modular exponentiation based on fast exponentiation or binary exponentiation, calculate x^n%y

// public class BitManipulation6{
//     public static int modularExpo(int x,int n,int y)
//     {
//         int ans=1;
//         x=(x%y);
//         while(n>0)
//         {
//             if((n&1)==1){
//                ans=(ans*x)%y;  
//             }
//             x=(x*x)%y;
//             n=n>>1;
//         }
//        return ans;
//     }

//     public static void main(String args[]){
//         int x=3,n=5,y=10;

//         int result=modularExpo(x,n,y);
//         System.out.println(x+"^"+n+"%"+y+" will be :"+result);
//     }
// }

//modular exponentiation based on fast exponentiation or binary exponentiation, calculate x^n%y

// public class BitManipulation6{
//     public static int fastExpo(int x,int n)
//     {
//         int ans=1;
//         while(n>0)
//         {
//             if((n&1)==1){
//                ans=ans*x;  
//             }
//             x=x*x;
//             n=n>>1;
//         }
//        return ans;
//     }

//     public static void main(String args[]){
//         int x=3,n=5,y=10;

//         int result=fastExpo(x,n);
//         System.out.println(x+"^"+n+" will be :"+result);

//         int modulus=result%y;
//         System.out.println(x+"^"+n+"%"+y+" will be :"+modulus);
//     }
// }