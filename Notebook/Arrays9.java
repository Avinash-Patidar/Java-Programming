//all subarrays of an array or their counts

// public class Arrays9{
//     public static void main(String args[]){
//       int numbers[]={2,4,6,8,10};

//       printSubarrays(numbers);
//     }

//     public static void printSubarrays(int numbers[])
//     {
//       int totalSubarray=0;
//       int n=numbers.length;
//       for(int i=0;i<n;i++)
//       {
//         for(int j=i;j<n;j++)
//         {
//             for(int k=i;k<=j;k++)
//             {
//                 System.out.print(numbers[k]+" ");
//             }
//             totalSubarray++;
//             System.out.println();
//         }
//         System.out.println();
//       }
//      System.out.println("total subarrays :"+totalSubarray);
//     }
// }

//sum of each single subarray of an array

// public class Arrays9{
//     public static void main(String args[]){
//       int numbers[]={2,4,6,8,10};

//       printSubarrays(numbers);
//     }

//     public static void printSubarrays(int numbers[])
//     {
//       int n=numbers.length;
//       for(int i=0;i<n;i++)
//       {
//         for(int j=i;j<n;j++)
//         {
//             int sum=0;
//             for(int k=i;k<=j;k++)
//             {
//                 sum=sum+numbers[k];
//             }
//             System.out.print("sum :"+sum);
//             System.out.println();
//         }
//         System.out.println();
//       }
//     }
// }

//minimum and maximum subarray sum(by brute force approach) :-

// import java.util.*;
// public class Arrays9{
//     public static void main(String args[]){
//       int numbers[]={2,4,6,8,10};

//       minmaxSubarraySum(numbers);
//     }

//     public static void minmaxSubarraySum(int numbers[])
//     {
//       int minimum=Integer.MAX_VALUE;
//       int maximum=Integer.MIN_VALUE;
//       int n=numbers.length;
//       for(int i=0;i<n;i++)
//       {
//         for(int j=i;j<n;j++)
//         {
//             int sum=0;
//             for(int k=i;k<=j;k++)
//             {
//                 sum=sum+numbers[k];
//             }
//             System.out.print("sum :"+sum);
//             if(minimum>sum){
//                 minimum=sum;
//             }
//             if(maximum<sum){
//                 maximum=sum;
//             }
//             System.out.println();
//         }
//         System.out.println();
//       }
//      System.out.println("minimum subarray sum :"+minimum);
//      System.out.println("maximum subarray sum :"+maximum);
//     }
// }

//minimum and maximum subarray sum(by prefix sum or prefix array approach) :-

// import java.util.*;
// public class Arrays9{
//     public static void main(String args[]){
//       int numbers[]={2,4,6,8,10};

//       minmaxSubarraySum(numbers);
//     }

//     public static void minmaxSubarraySum(int numbers[])
//     {
//       int sum=0;
//       int minimum=Integer.MAX_VALUE;
//       int maximum=Integer.MIN_VALUE;
//       int n=numbers.length;
//       int prefix[]=new int[n];

//       prefix[0]=numbers[0];
//       for(int i=1;i<n;i++){
//         //prefix[i]=prefix[i-1]+numbers[i]
//         prefix[i]=prefix[i-1]+numbers[i];
//       }

//       for(int i=0;i<n;i++)
//       {
//         for(int j=i;j<n;j++)
//         {
//             //prefix[j]-prefix[i-1]
//             sum=((i==0)?prefix[j]:prefix[j]-prefix[i-1]);

//             System.out.println("sum :"+sum);
//             if(minimum>sum){
//                 minimum=sum;
//             }
//             if(maximum<sum){
//                 maximum=sum;
//             }
//         }
//         System.out.println();
//       }
//      System.out.println("minimum subarray sum :"+minimum);
//      System.out.println("maximum subarray sum :"+maximum);
//     }
// }

//minimum and maximum subarray sum(by kadanes algorithm) :-

// import java.util.*;
// public class Arrays9{
//     public static void main(String srga[]){
//         int numbers[]={2,4,6,8,10};

//         minmaxSubarraySum(numbers);
//     }

//     public static void minmaxSubarraySum(int numbers[])
//     {
//         int minimum=Integer.MAX_VALUE;
//         int maximum=Integer.MIN_VALUE;
//         int n=numbers.length;
//         int currentSum=0;
//         for(int i=0;i<n;i++)
//         {
//           currentSum=currentSum+numbers[i];
//           if(currentSum<0){
//             currentSum=0;
//           }

//           minimum=Math.min(minimum,currentSum);
//           maximum=Math.max(maximum,currentSum);
//         }
//         System.out.println("minimum subarray sum :"+minimum);
//         System.out.println("maximum subarray sum :"+maximum);
//     }
// }

//if all array elements are negative

// import java.util.*;
// public class Arrays9{
//     public static void main(String args[]){
//         int numbers[]={-2,-4,-6,-8,-10};
  
//         minmaxSubarraySum(numbers);
//     }

//     public static void minmaxSubarraySum(int numbers[])
//     {
//         boolean isNegative=true;
//         for(int i=0;i<numbers.length;i++)
//         {
//          if(numbers[i]>0){
//             isNegative=false;
//             break;
//          }
//         }
//         if(isNegative==true)
//         {
//             int n=numbers.length;
//             int maximum=Integer.MIN_VALUE;
//             int currentSum=0;
//             for(int i=0;i<n;i++)
//             {
//               maximum=Math.max(maximum,numbers[i]);
//               currentSum=currentSum+numbers[i];
//             }
//             System.out.println("minimum subarray sum :"+currentSum);
//             System.out.println("maximum subarray sum :"+maximum);
//         }
//         else{
//             System.out.println("some or all numbers are positive!!");
//         }
//     }
// }
