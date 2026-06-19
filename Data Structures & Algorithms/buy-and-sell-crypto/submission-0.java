class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int min = prices[0];
        int max = 0;
        for(int i=1;i<n;i++){
             if(max < (prices[i] - min) ){
                max = prices[i] - min;
            }
            if(min>prices[i]){
                min = prices[i];
            }
        }
        return max;
    }
}
