//find all prime number between 2 to n

import java.util.*;
public class Function4{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a range(2 to n) :");
        int n=sc.nextInt();
        
        primeRange(n);
    }

    public static boolean primeNumber(int number)
    {
        for(int i=2;i<=Math.sqrt(number);i++){
            if(number%i==0){
                return false;
            }
        }
        return true;
    }

    public static void primeRange(int n)
    {
        for(int i=2;i<=n;i++){
            boolean result=primeNumber(i);
            if(result){
                System.out.print(i+" ");
            }
        }
    }
}