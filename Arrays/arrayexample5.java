package Arrays;
// leetcode P121 Buy and Sell Stock

public class arrayexample5 {
    public static void main(String[] args) {
       int [] price = {7,2,4,3,8};
       int maxProfit = 0;       
       int minPrice = Integer.MAX_VALUE;
         for (int i : price) {
              if (price[i] < minPrice) {
                minPrice = price[i];
              } else if (price[i] - minPrice > maxProfit) {
                maxProfit = price[i] - minPrice;
              }
         }
         System.out.println(maxProfit);


    }
        
        // int [] prices = {7,1,5,3,6,4};
        // int maxProfit = 0; 

        // for (int i = 0; i < prices.length; i++) {

        //     for(int j = 0; j < prices.length; j++) {
        //         if((prices[j] - prices[i]) > maxProfit)maxprofit = prices[j] > prices[i]);
                    
        //         }
                
        //     }
        //     System.out.println(maxProfit);

        // }
            
    
    
}
