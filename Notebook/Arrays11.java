//trapping rainwater(using helper arrays)

// import java.util.*;
// public class Arrays11{
//     public static void main(String args[]){
//         int heights[]={4,2,0,6,3,2,5};

//         int trappedWater=trappingRainwater(heights);
//         System.out.println("total trapped water will be :"+trappedWater);
//     }

//     public static int trappingRainwater(int heights[])
//     {
//         int n=heights.length;
//         int lmax[]=new int[n];
//         int rmax[]=new int[n];

//         lmax[0]=heights[0];
//         rmax[n-1]=heights[n-1];

//         //left maximum
//         for(int i=1;i<n;i++)
//         {
//             lmax[i]=Math.max(heights[i],lmax[i-1]);
//         }

//         //right maximum
//         for(int i=n-2;i>=0;i--)
//         {
//             rmax[i]=Math.max(heights[i],rmax[i+1]);
//         }

//         int sum=0;
//         int width=1;
//         for(int i=0;i<n;i++)
//         {
//             int waterLevel=Math.min(lmax[i],rmax[i]);
//             int trappedWater=(waterLevel-heights[i])*width;
//             sum=sum+trappedWater;
//         }
//       return sum;
//     }
// }

//trapping rainwater(using two pointer approach)

// import java.util.*;
// public class Arrays11{
//     public static void main(String args[]){
//         int heights[]={4,2,0,6,3,2,5};

//         int trappedWater=trappingRainwater(heights);
//         System.out.println("total trapped rainwater will be :"+trappedWater);
//     }

//     public static int trappingRainwater(int heights[])
//     {
//         int n=heights.length;
//         int l=0,r=n-1;
//         int lmax=0,rmax=0;
//         int sum=0;
//         while(l<=r)
//         {
//          int trappedWater=0;
//          lmax=Math.max(heights[l],lmax);
//          rmax=Math.max(heights[r],rmax);
//          if(lmax<rmax){
//             trappedWater=lmax-heights[l];
//             sum=sum+trappedWater;
//             l++;
//          }
//          else{
//             trappedWater=rmax-heights[r];
//             sum=sum+trappedWater;
//             r--;
//          }
//         }
//         return sum;
//     }
// }