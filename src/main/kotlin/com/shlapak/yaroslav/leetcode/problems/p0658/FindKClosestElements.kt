package com.shlapak.yaroslav.leetcode.problems.p0658

import java.util.PriorityQueue
import kotlin.math.abs

/**
 * LeetCode 658: Find K Closest Elements.
 *
 * Finds the k values closest to a target in a sorted array and returns them in ascending order.
 *
 * @see <a href="https://leetcode.com/problems/find-k-closest-elements/">Problem statement</a>
 */
class FindKClosestElements {
    class BinarySearchAndTwoPointers {
        /**
         * Finds the first element greater than or equal to [x], then expands a window
         * from that insertion point. Equal distances favor the smaller element.
         *
         * Time: O(log n + k), where n is the size of [arr].
         * Space: O(1) auxiliary, O(k) for the returned list.
         */
        fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
            var l = 0
            var r = arr.size

            // Find the insertion point with binary search.
            while (l < r) {
                val mid = l + (r - l) / 2
                if (arr[mid] < x) {
                    l = mid + 1
                } else {
                    r = mid
                }
            }

            // Sliding window: both pointers start outside the empty window around x.
            r = l
            l--

            for (i in 0 until k) {
                when {
                    l < 0 -> r++
                    r == arr.size -> l--
                    x - arr[l] <= arr[r] - x -> l--
                    else -> r++
                }
            }

            return arr.slice(l + 1 until r)
        }
    }

    class BinarySearchWindowStart {
        /**
         * Searches the possible starting positions of a window of length [k].
         * The comparison between its left endpoint and the first value after the window
         * determines whether to search further right. Ties favor the earlier window.
         *
         * Requires [arr] to be sorted in ascending order.
         *
         * Time: O(log(n - k + 1) + k), where n is the size of [arr].
         * Space: O(1) auxiliary, O(k) for the returned list.
         */
        fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
            val res = mutableListOf<Int>()
            var l = 0
            var r = arr.size - k
            while (l < r) {
                val mid = (l + r) / 2
                if (x - arr[mid] > arr[mid + k] - x) {
                    l = mid + 1
                } else {
                    r = mid
                }
            }

            for (i in 0 until k) {
                res.add(arr[l + i])
            }
            return res
        }
    }

    class BoundedValueHeap {
        /**
         * Keeps the k closest values in a max heap, calculating distances in the comparator.
         * Farther values and larger values at equal distances are removed first.
         * The input array is unchanged.
         *
         * Time: O(n log(k + 1)), where n is the size of [arr].
         * Space: O(k), including the heap and output.
         */
        fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
            // |a - x| < |b - x|, or
            // |a - x| == |b - x| and a < b
            // Input: arr = [1,1,2,3,4,5], k = 4, x = -1
            // Output: [1,1,2,3]
            // Values [1,2,3,4] have distances [2,3,4,5] from x.
            val maxHeap = PriorityQueue<Int>(k + 1) { first, second ->
                if (abs(first - x) == abs(second - x)) {
                    // compareTo returns 1, -1, or 0 depending on the value ordering.
                    second.compareTo(first)
                } else {
                    // For x = -1, values [1,1,2,3] have distances [2,2,3,4].
                    abs(second - x).compareTo(abs(first - x))
                }
            }

            for (value in arr) { // n iterations
                maxHeap.offer(value) // O(log(k + 1))
                if (maxHeap.size > k) {
                    maxHeap.poll() // O(log(k + 1))
                }
            }

            val result = IntArray(k)
            for (i in result.indices) { // k iterations
                result[i] = maxHeap.poll()
            }
            result.sort()
            return result.toList()
        }
    }

    class BoundedPairHeap {
        /**
         * Stores each value with its precomputed distance in a max heap of at most k entries.
         * A custom comparator ranks larger distances and then larger values first.
         * The retained values are sorted before returning.
         *
         * Time: O(n log(k + 1)), where n is the size of [arr].
         * Space: O(k), including the heap and output.
         */
        fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
            val maxHeap = PriorityQueue<Pair<Int, Int>> { first, second ->
                if (first.second == second.second) {
                    second.first.compareTo(first.first)
                } else {
                    second.second.compareTo(first.second)
                }
            }

            for (value in arr) {
                maxHeap.offer(value to abs(value - x))
                if (maxHeap.size > k) {
                    maxHeap.poll()
                }
            }

            return maxHeap.map { it.first }.sorted()
        }
    }

    class BoundedPairHeapWithComparator {
        /**
         * Uses a bounded max heap of value-distance pairs with a chained Kotlin comparator.
         * Removes the farthest value, preferring to discard the larger value on a tie.
         *
         * Time: O(n log(k + 1)), where n is the size of [arr].
         * Space: O(k), including the heap and output.
         */
        fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
            // Create a max heap that stores pairs of (element, absolute difference from x).
            // The heap is ordered by:
            // 1. Descending order of absolute difference (so largest differences are at top)
            // 2. Descending order of element value (so larger elements come first when distances are equal)
            // This ensures we can efficiently remove the "farthest" element when needed.
            val maxHeap = PriorityQueue<Pair<Int, Int>>(
                compareByDescending<Pair<Int, Int>> { it.second }.thenByDescending { it.first }
            )

            for (value in arr) {
                val distance = abs(value - x)
                maxHeap.offer(value to distance)

                // If heap size exceeds k, remove the element according to the rule.
                if (maxHeap.size > k) {
                    maxHeap.poll()
                }
            }

            // Convert the heap to a list of the elements,
            // and sort them to return in ascending order.
            return maxHeap.map { it.first }.sorted()
        }
    }

    class UnboundedPairHeap {
        /**
         * Inserts every distance-value pair into a min heap, then extracts the k closest.
         * The comparator prioritizes smaller distances and smaller values on equal distances.
         *
         * Time: O(n log(n + 1)), where n is the size of [arr].
         * Space: O(n), including the heap and output.
         */
        fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
            val minHeap = PriorityQueue<Pair<Int, Int>>(
                compareBy<Pair<Int, Int>> { it.first }.thenBy { it.second }
            )

            for (value in arr) {
                minHeap.offer(abs(value - x) to value)
            }

            val result = mutableListOf<Int>()
            repeat(k) {
                result.add(minHeap.poll().second)
            }

            return result.sorted()
        }
    }
}
