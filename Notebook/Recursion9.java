// //binary String problem

// public class Recursion9{
//     public static void binaryString(int n,String str)
//     {
//       if(str.length()==n){
//         System.out.println(str);
//         return;
//       }

//       binaryString(n,str+0);
//       binaryString(n,str+1);
//     }

//     public static void main(String args[]){
//         String str="";
//         int n=4;

//         binaryString(n,str);
//     }
// }

// //binary String problem without consecutive 1's

// public class Recursion9{
//     public static void binaryString(int n,int lastPlace,String str)
//     {
//       if(str.length()==n){
//         System.out.println(str);
//         return;
//       }

//       binaryString(n,0,str+0);
//       if(lastPlace!=1){
//        binaryString(n,1,str+1);
//       }
//     }

//     public static void main(String args[]){
//         String str="";
//         int n=4;

//         binaryString(n,0,str);
//     }
// }

//binary String problem without consecutive 0's

// public class Recursion9{
//     public static void binaryString(int n,int lastPlace,String str)
//     {
//       if(str.length()==n){
//         System.out.println(str);
//         return;
//       }

//       binaryString(n,1,str+1);
//       if(lastPlace!=0){
//        binaryString(n,0,str+0);
//       }
//     }

//     public static void main(String args[]){
//         String str="";
//         int n=4;

//         binaryString(n,1,str);
//     }
// }

// public class Recursion9{
//     public static void binaryString(int n,int lastPlace,StringBuilder str)
//     {
//       if(str.length()==n){
//         System.out.println(str);
//         return;
//       }

//       binaryString(n,0,str.append(0));
//       str.deleteCharAt(str.length()-1);
//       if(lastPlace!=1){
//        binaryString(n,1,str.append(1));
//        str.deleteCharAt(str.length()-1);
//       }
//     }

//     public static void main(String args[]){
//         StringBuilder str=new StringBuilder("");
//         int n=4;
        
//         binaryString(n,0,str);
//     }
// }