package arrays.easy

/**
 * Finds the zero-based indices of the two numbers in the array whose sum equals the given target.
 *
 * @param nums array of integers to search through.
 * @param target desired sum of the selected pair.
 * @return an [IntArray] containing the indices (i, j) with i < j whose values add up to [target].
 * @throws IllegalArgumentException if no valid pair exists in [nums].
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */
fun twoSum(nums: IntArray, target: Int): IntArray {
    val seen = HashMap<Int, Int>()
    for (j in nums.indices) {
        val complement = target - nums[j]
        val i = seen[complement]
        if (i != null) {
            return intArrayOf(i, j)
        }
        seen[nums[j]] = j
    }
    throw IllegalArgumentException("No pair of numbers sums to $target.")
}
