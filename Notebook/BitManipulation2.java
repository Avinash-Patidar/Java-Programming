//get ith bit of a given number

// public class BitManipulation2{
//     public static int getIthBit(int num,int i)
//     {
//         int bitMask=1<<i;

//         if((num&bitMask)==0){
//             return 0;
//         }
//         else{
//             return 1;
//         }
//     }

//     public static void main(String args[]){
//         int number=10;
//         int i=1;
//         int iThBit=getIthBit(number,i);

//         System.out.println(i+" th bit of "+number+" is :"+iThBit);//1
//     }
// }

//set ith bit of a given number

// public class BitManipulation2{
//     public static int setIthBit(int num,int i)
//     {
//         int bitMask=1<<i;

//         num=(num|bitMask);
//         return num;
//     }

//     public static void main(String args[]){
//         int number=10;

//         int result=setIthBit(number,3);
//         System.out.println("changed number :"+result);
//     }
// }

//clear ith bit of a given number

// public class BitManipulation2{
//     // public static int clearIthBit(int num,int i)
//     // {
//     //     int bitMask=~(1<<i);

//     //     num=(num&bitMask);
//     //     return num;
//     // }
    
//     public static int clearIthBit(int num,int i)
//     {
//         int bitMask=(1<<i);

//         int ans=(num&bitMask);
//         num=num-ans;
//         return num;
//     }

//     public static void main(String args[]){
//         int number=10;

//         int result=clearIthBit(number,1);
//         System.out.println("changed number :"+result);//8
//     }
// }