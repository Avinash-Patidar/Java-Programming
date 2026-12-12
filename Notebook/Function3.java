//given number is prime or not

import java.util.*;
public class Function3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number(number>1) :");
        int num=sc.nextInt();
          
        boolean result=primeNumber(num);
        if(result){
            System.out.println(num+" is prime!!");
        }
        else{
            System.out.println(num+" is composite!!");
        }
    }

    public static boolean primeNumber(int num)
    {
        for(int i=2;i<=Math.sqrt(num);i++){
            if((num%i)==0){
                return false;
            }
        }
        return true;
    }

    // public static boolean primeNumber(int num)
    // {
    //     for(int i=2;i*i<=num;i++){
    //         if((num%i)==0){
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // public static boolean primeNumber(int num)
    // {
    //     boolean isPrime=true;
    //     for(int i=2;i*i<=num;i++){
    //         if((num%i)==0){
    //             isPrime=false;
    //             break;
    //         }
    //     }
    //     return isPrime;
    // }

    // public static boolean primeNumber(int num)
    // {
    //     boolean isPrime=true;
    //     for(int i=2;i<=num-1;i++){
    //         if((num%i)==0){
    //             isPrime=false;
    //             break;
    //         }
    //     }
    //     return isPrime;
    // }

    // public static boolean primeNumber(int num)
    // {
    //     int i;
    //     for(i=2;i<=num;i++){
    //         if((num%i)==0){
    //           break;
    //         }
    //     }
    //     if(num==i){
    //         return true;
    //     }
    //     else{
    //         return false;
    //     }
    // }
}

