//clear range of bits from a given number

// public class BitManipulation3{
//     public static int clearBitsInRange(int num,int i,int j)
//     {
//       int a=-1<<(j+1);
//       int b=(1<<i)-1;
//       int bitMask=a|b;

//       num=(num&bitMask);
//       return num;
//     }

//     public static void main(String args[]){
//         int number=2515;

//         int result=clearBitsInRange(number,2,7);
//         System.out.println("changed number :"+result);
//     }
// }

//clear last i bits of a given number

// public class BitManipulation3{
//     public static int clearIBits(int num,int i)
//     {
//         int bitMask=-1<<i;

//         num=(num&bitMask);
//         return num;
//     }

//     public static void main(String args[]){
//         int number=15;

//         int result=clearIBits(number,2);
//         System.out.println("changed number :"+result);//12
//     }
// }
