class Solution {
    public int maxProfit(int[] prices) {
       int max_profit= 0;
       int min_price=Integer.MAX_VALUE;
       for(int price:prices){
         
        int current_price =price;
        if(current_price<min_price){
            min_price=current_price;
        } 
         else if((current_price-min_price)>max_profit){
            max_profit=current_price-min_price;
         }
       }
       return max_profit;
    }
}