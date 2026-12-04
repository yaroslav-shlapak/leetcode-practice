package com.shlapak.yaroslav.leetcode.problems.p1234

/**
 * LeetCode 1234: Replace the Substring for Balanced String.
 *
 * Finds the shortest substring that can be replaced to balance the string.
 *
 * @see <a href="https://leetcode.com/problems/replace-the-substring-for-balanced-string/">Problem statement</a>
 */
class ReplaceTheSubstringForBalancedString {
    /**
     * Tries each starting position and extends the replacement until the outside counts fit.
     *
     * Time: O(n²). Space: O(1), for the fixed uppercase alphabet.
     */
    class BruteForce {
        fun balancedString(s: String): Int {
            val total = IntArray(26)
            for (c in s) total[c - 'A']++
            val target = s.length / 4
            fun fits(counts: IntArray): Boolean =
                counts['Q' - 'A'] <= target && counts['W' - 'A'] <= target &&
                    counts['E' - 'A'] <= target && counts['R' - 'A'] <= target

            if (fits(total)) return 0
            var answer = s.length
            for (left in s.indices) {
                val outside = total.copyOf()
                for (right in left until s.length) {
                    outside[s[right] - 'A']--
                    if (fits(outside)) {
                        answer = minOf(answer, right - left + 1)
                        break
                    }
                }
            }
            return answer
        }
    }

    /**
     * Optimally shrinks a window while every character outside it occurs at most n / 4 times.
     * The window can then be filled with the missing characters.
     *
     * Time: O(n). Space: O(1), for the fixed uppercase alphabet.
     */
    class SlidingWindow {
        fun balancedString(s: String): Int {
            val counts = IntArray(26)
            for (c in s) counts[c - 'A']++
            val target = s.length / 4

            fun isBalanced(): Boolean =
                counts['Q' - 'A'] <= target && counts['W' - 'A'] <= target &&
                    counts['E' - 'A'] <= target && counts['R' - 'A'] <= target

            if (isBalanced()) return 0

            var left = 0
            var answer = s.length
            for (right in s.indices) {
                counts[s[right] - 'A']--
                while (isBalanced()) {
                    answer = minOf(answer, right - left + 1)
                    counts[s[left] - 'A']++
                    left++
                }
            }
            return answer
        }
    }
}
