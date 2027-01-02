class Solution {
    fun findMin(nums: IntArray): Int {

        if(nums.isEmpty()) throw IllegalArgumentException("Array is empty")
        var min = nums[0]

        for(i in 1 until nums.size) {
            min = Math.min(min, nums[i])
        }
        return min
    }
}
