public class BuyandSell {
    
 public static int buyAndsellStocks(int prices[]){   // call by referance

                    int buyValue = Integer.MAX_VALUE;
                     int maxProfit = 0;

                         for( int i=0; i<prices.length; i++){
                               
                                   if (buyValue > prices[i]){  //always true
                                     buyValue = prices[i];
                                   }     
                                   else{
                                        int profit = prices[i] - buyValue;
                                               maxProfit = Math.max(maxProfit, profit);
                                   }
                         }
                           return maxProfit;
      }
         public static void main(String[] args) {
            
                     int prices[] = {7 , 1 , 5 , 3 , 6 , 3}; // here is my array
                   System.out.println(buyAndsellStocks(prices));
         } 
}


