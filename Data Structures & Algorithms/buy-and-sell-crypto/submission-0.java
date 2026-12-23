class Solution {
    public int maxProfit(int[] prices) {
        int l=0;int r=l+1;int maxP=0;
        while(r<prices.length){
            if(prices[l]<prices[r]){
                int profit = prices[r]-prices[l];
                maxP = Math.max(maxP,profit); 
            }else{
                l=r;
            }
            r++;
        }
        return maxP;



//         int maxProfit = 0;

//         for (int i = 0; i < prices.length - 1; i++) {
//         for (int j = i + 1; j < prices.length; j++) {
//           int  profit = prices[j]-prices[i];
//             if(profit>maxProfit){
//                 maxProfit = profit;
//             }
//     }
// }
// return maxProfit;


    }
}
