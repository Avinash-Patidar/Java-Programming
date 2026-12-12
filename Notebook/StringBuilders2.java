//there are four ways to create an StringBuilder

// public class StringBuilders2{
//       public static void main(String args[]){
//             // StringBuilder sb=new StringBuilder();

//             // System.out.println(sb.length());//0
//             // System.out.println(sb.capacity());//16

//             // StringBuilder sb=new StringBuilder(100);

//             // System.out.println(sb.length());//0
//             // System.out.println(sb.capacity());//100

//             // StringBuilder sb=new StringBuilder("");

//             // System.out.println(sb.length());//0
//             // System.out.println(sb.capacity());//16

//             // StringBuilder sb=new StringBuilder("hello");

//             // System.out.println(sb.length());//5
//             // System.out.println(sb.capacity());//21

//             // StringBuilder sb1=new StringBuilder("hello");
//             // StringBuilder sb2=new StringBuilder(sb1);
//             // System.out.println(sb2.length());//5
//             // System.out.println(sb2.capacity());//21
//       }
// }

//how resize the capacity of StringBuilder dynamically when the length exceed the capacity

// public class StringBuilders2{
//       public static void main(String args[]){
//         StringBuilder sb=new StringBuilder("");

//         System.out.println(sb);
//         System.out.println(sb.length());//0
//         System.out.println(sb.capacity());//16

//         sb.append("abcdefghijklmnop");

//         System.out.println(sb);
//         System.out.println(sb.length());//16
//         System.out.println(sb.capacity());//16

//         sb.append("q");//new_capacity=(old_capacity*2)+2

//         System.out.println(sb);
//         System.out.println(sb.length());//17
//         System.out.println(sb.capacity());//34

//         sb.append("avinashpatidar123");

//         System.out.println(sb);
//         System.out.println(sb.length());//34
//         System.out.println(sb.capacity());//34

//         sb.append("z");//new_capacity=(old_capacity*2)+2

//         System.out.println(sb);
//         System.out.println(sb.length());//35
//         System.out.println(sb.capacity());//70
//       }
// }