package com.shlapak.yaroslav.leetcode.problems.p0912

/**
 * LeetCode 912: Sort an Array.
 *
 * Sorts an integer array in ascending order.
 *
 * @see <a href="https://leetcode.com/problems/sort-an-array/">Problem statement</a>
 */
class SortAnArray {
    class MergeSort {
        /**
         * Recursively sorts two halves, then merges them using one shared buffer.
         * Writes the sorted values back into [nums] and returns the same array.
         *
         * Time: O(n log n).
         * Space: O(n) for the buffer plus O(log n) for the call stack.
         */
        fun sortArray(nums: IntArray): IntArray {
            sortRange(nums, IntArray(nums.size), 0, nums.size)
            return nums
        }

        private fun sortRange(nums: IntArray, buffer: IntArray, start: Int, end: Int) {
            if (end - start < 2) return

            val mid = start + (end - start) / 2
            sortRange(nums, buffer, start, mid)
            sortRange(nums, buffer, mid, end)

            var left = start
            var right = mid
            for (index in start until end) {
                buffer[index] = if (right == end || (left < mid && nums[left] <= nums[right])) {
                    nums[left++]
                } else {
                    nums[right++]
                }
            }

            for (index in start until end) {
                nums[index] = buffer[index]
            }
        }
    }

    class HeapSort {
        /**
         * Builds a max heap bottom-up, then moves each maximum to the end of the shrinking heap.
         * Sorts [nums] in place and returns the same array.
         *
         * Time: O(n log n) in the worst case.
         * Space: O(1) auxiliary space.
         */
        fun sortArray(nums: IntArray): IntArray {
            for (parent in (nums.size / 2 - 1) downTo 0) {
                siftDown(nums, parent, nums.size)
            }

            for (end in nums.lastIndex downTo 1) {
                val maximum = nums[0]
                nums[0] = nums[end]
                nums[end] = maximum
                siftDown(nums, 0, end)
            }

            return nums
        }

        private fun siftDown(nums: IntArray, start: Int, heapSize: Int) {
            var parent = start
            val value = nums[parent]

            // Move the larger child up until the original value can settle into the heap.
            while (parent < heapSize / 2) {
                var child = parent * 2 + 1
                val right = child + 1
                if (right < heapSize && nums[right] > nums[child]) {
                    child = right
                }
                if (value >= nums[child]) break

                nums[parent] = nums[child]
                parent = child
            }

            nums[parent] = value
        }
    }
}
