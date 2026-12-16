class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        var n = nums.size
        var left  = IntArray(n){1}
        var right = IntArray(n){1}

        for(i in 1 until n){
            left[i] = left[i-1] * nums[i-1]
        }

        for(i in n-2 downTo 0) {
            right[i] = right[i+1] * nums[i+1]
        }

        return IntArray(n){i -> left[i] * right[i]}
    }
 }
