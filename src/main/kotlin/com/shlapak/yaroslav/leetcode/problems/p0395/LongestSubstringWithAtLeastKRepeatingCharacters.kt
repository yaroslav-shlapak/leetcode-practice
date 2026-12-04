package com.shlapak.yaroslav.leetcode.problems.p0395

/**
 * LeetCode 395: Longest Substring with At Least K Repeating Characters.
 *
 * Finds the longest substring in which every character occurs at least k times.
 *
 * @see <a href="https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/">Problem statement</a>
 */
class LongestSubstringWithAtLeastKRepeatingCharacters {
    /**
     * Splits each range at every occurrence of a letter whose frequency is below k.
     * A valid substring must lie entirely within one of the remaining ranges.
     *
     * Time: O(26n) for a string of length n. Ranges at each depth are disjoint,
     * and each split removes at least one distinct letter from every child range.
     * Space: O(1) for the fixed alphabet, with 26 counters per active call and
     * at most 26 calls on the stack for nonempty ranges.
     */
    class DivideAndConquer {
        fun longestSubstring(s: String, k: Int): Int {
            if (k == 1) return s.length

            fun solve(start: Int, end: Int): Int {
                val length = end - start
                if (length < k) return 0

                val frequencies = IntArray(26)
                for (index in start until end) {
                    frequencies[s[index] - 'a']++
                }

                var longest = 0
                var segmentStart = start
                for (index in start until end) {
                    if (frequencies[s[index] - 'a'] < k) {
                        longest = maxOf(longest, solve(segmentStart, index))
                        segmentStart = index + 1
                    }
                }

                if (segmentStart == start) return length
                return maxOf(longest, solve(segmentStart, end))
            }

            return solve(0, s.length)
        }
    }
}
