//update ith bit of a given number

// public class BitManipulation7{
//     //set ith bit of a given number
//     public static int setIthBit(int num,int i)
//     {
//       int bitMask=1<<i;
//       num=(num|bitMask);
//       return num;
//     }
//     //clear ith bit of a given number
//     public static int clearIthBit(int num,int i)
//     {
//         int bitMask=~(1<<i);
//         num=(num&bitMask);
//         return num;
//     }
    
//     public static int updateIthBit(int num,int i,int newBit)
//     {
//         if(newBit==1){
//             num=setIthBit(num,i);
//             return num;
//         }
//         else{
//             num=clearIthBit(num,i);
//             return num;
//         }
//     }

//     public static int updateIthBit(int num,int i,int newBit)
//     {
//         num=clearIthBit(num,i);

//         num=num|(newBit<<i);
//         return num;
//     }

//     public static void main(String args[]){
//         int number=10;//0000 1010
//         int i=3;
//         int val=0;
//         int result=updateIthBit(number,i,val);

//         System.out.println("changed number :"+result);
//     }
// }

// public class BitManipulation7{
//     public static int updateIthBit(int num,int i,int newBit)
//     {
//       int bitMask=(1<<i);
//       if(newBit==1){
//         num=(num|bitMask);
//         return num;
//       }
//       else{
//         bitMask=~(bitMask);
//         num=(num&bitMask);
//         return num;
//       }
//     }

//     public static void main(String args[]){
//         int number=10;//0000 1010
//         int i=1;
//         int val=0;
//         int result=updateIthBit(number,i,val);

//         System.out.println("changed number :"+result);
//     }
// }