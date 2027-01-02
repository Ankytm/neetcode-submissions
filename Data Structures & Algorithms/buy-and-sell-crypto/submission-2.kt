class Solution {
    fun maxProfit(prices: IntArray): Int {

        var maxProfit = 0

        var l = 0
        var r = 1

        while(r < prices.size) {
            if(prices[r] > prices[l]) {
                val diff = prices[r] - prices[l]
                maxProfit = Math.max(maxProfit, diff)
            } else {
               l = r
            }
            r++
        }

        return maxProfit

    }
}
