// //count the number of set bits in a binary number

// public class BitManipulation4{
//     public static int countSetBits(int num)
//     {
//         int count=0;

//         while(num>0)
//         {
//             if((num&1)==1){//check our LSB
//                 count++;
//             }
//             num=num>>1;
//         }
//         return count;
//     }

//     public static void main(String args[]){
//         int number=15;

//         int result=countSetBits(number);
//         System.out.println("total count of set bits in "+number+" is :"+result);
//     }
// }

// //count the number of clear bits in a binary number

// public class BitManipulation4{
//     public static int countClearBits(int num)
//     {
//         int count=0;

//         while(num>0)
//         {
//             if((num&1)==0){//check our LSB
//                 count++;
//             }
//             num=num>>1;
//         }
//         return count;
//     }

//     public static void main(String args[]){
//         int number=8;
        
//         int result=countClearBits(number);
//         System.out.println("total count of clear bits in "+number+" is :"+result);
//     }
// }