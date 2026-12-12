//buy and sell stocks

// import java.util.*;
// public class Arrays10{
//     public static void main(String args[]){
//         int prices[]={7,1,5,3,6,4};

//         int maximumProfit=buyAndSellStocks(prices);
//         System.out.println("maximum profit will be :"+maximumProfit);
//     }

//     public static int buyAndSellStocks(int prices[])
//     {
//       int maxProfit=0;
//       int costPrice=Integer.MAX_VALUE;
//       for(int i=0;i<prices.length;i++)
//       {
//         if(costPrice<prices[i]){
//             //profit=s.p.-c.p.
//             int profit=prices[i]-costPrice;
//             maxProfit=Math.max(maxProfit,profit);
//         }
//         else{
//             costPrice=prices[i];
//         }
//       }
//       return maxProfit;
//     }
// }
