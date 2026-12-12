//scope
//method scope //block scope //class scope

// public class Function7{
//     public static void main(String args[]){
//       System.out.println("a is ="+a);//error
//       int a=10;
//       System.out.println("a is ="+a);
//     }

//     public static void printA()
//     {
//       System.out.println("a is ="+a);//error
//     }
// }

// public class Function7{
//     public static void main(String args[]){
//        {
//         int a=10;
//         System.out.println("a is ="+a);
//        }
//      System.out.println("a is ="+a);//error
//     }
// }

// public class Function7{
//     public static void main(String args[]){
//         for(int i=1;i<=10;i++){
//             System.out.print(i+" ");
//         }
//        System.out.println(i);//error
//     }
// }

// public class Function7{
//     public static void main(String args[]){
//        int a=25;
//        {
//         System.out.println("a inside block ="+a);//25
//        }
//       System.out.println("a outside block ="+a);//25
//     }

//     public static void main(String args[]){
//        int a=25;
//        {
//         System.out.println("a inside block ="+a);//25
//         a=30;
//        }
//       System.out.println("a outside block ="+a);//30
//     }
// }

// public class Function7{
//     public static void main(String args[]){
//         int i;
//         for(i=1;i<=10;i++){
//             System.out.print(i+" ");//1 2 3 4 5 6 7 8 9 10
//         }
//        System.out.println(i);//11
//     }
// }

