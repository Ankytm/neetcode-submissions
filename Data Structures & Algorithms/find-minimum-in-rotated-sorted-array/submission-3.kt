class Solution {
    fun findMin(nums: IntArray): Int {

        var min = Int.MAX_VALUE

        for(num in nums) {
            min = Math.min(min, num)
        }
        return min
    }
}
