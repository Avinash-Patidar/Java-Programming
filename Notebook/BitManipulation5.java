//check if a given number written in the form of two to the power or not

// public class BitManipulation5{
//     public static boolean twosPower(int num)
//     {
//       return (num&(num-1))==0;
//     }

//     public static void main(String args[]){
//         int number=16;

//         boolean result=twosPower(number);
//         if(result){
//             System.out.println(number+" can written in the form of two to the power!!");
//         }
//         else{
//             System.out.println(number+" cannot written in the form of two to the power!!");
//         }
//     }
// }

//or

// public class BitManipulation5{
//     public static int countSetBits(int num)
//     {
//         int count=0;

//         while(num>0)
//         {
//             if((num&1)==1){
//                 count++;
//             }
//             num=num>>1;
//         }
//         return count;
//     }

//     public static void main(String args[]){
//         int number=16;
        
//         int result=countSetBits(number);
//         if(result==1){
//             System.out.println(number+" can written in the form of two to the power!!");
//         }
//         else{
//             System.out.println(number+" cannot written in the form of two to the power!!");
//         }
//     }
// }