//container with most water :-

// import java.util.*;

// public class ArrayList11{
//     public static int storeWater(ArrayList<Integer> height)
//     {
//       int maxWater=0;
//       for(int i=0;i<height.size();i++)
//       {
//         for(int j=(i+1);j<height.size();j++)
//         {
//           int ht=Math.min(height.get(i),height.get(j));
//           int width=j-i;

//           int currWater=ht*width;
//           maxWater=Math.max(currWater,maxWater);
//         }
//       }
//       return maxWater;
//     }

//     public static void main(String args[]){
//         ArrayList<Integer> height=new ArrayList<>();
//         height.add(1);
//         height.add(8);
//         height.add(6);
//         height.add(2);
//         height.add(5);
//         height.add(7);

//         int mostWater=storeWater(height);
//         System.out.println("formed the largest container with most water :"+mostWater+" unit");
//     }
// }

// import java.util.*;

// public class ArrayList11{
//     public static int storeWater(ArrayList<Integer> height)
//     {
//       int maxWater=0;
//       int st=0,end=height.size()-1;

//       while(st<end)
//       {
//         int ht=Math.min(height.get(st),height.get(end));
//         int width=end-st;

//         int currWater=ht*width;
//         System.out.println("current water :"+currWater);
//         maxWater=Math.max(currWater,maxWater);

//         if(height.get(st)<height.get(end)){
//             st++;
//         }
//         else{
//             end--;
//         }
//       }
//       return maxWater;
//     }

//     public static void main(String args[]){
//         ArrayList<Integer> height=new ArrayList<>();
//         height.add(1);
//         height.add(8);
//         height.add(6);
//         height.add(2);
//         height.add(5);
//         height.add(7);

//         int mostWater=storeWater(height);
//         System.out.println("formed the largest container with most water :"+mostWater+" unit");
//     }
// }