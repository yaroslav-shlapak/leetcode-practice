package com.shlapak.yaroslav.leetcode.problems.p0680

/**
 * LeetCode 680: Valid Palindrome II.
 *
 * Checks whether a string becomes a palindrome after at most one deletion.
 *
 * @see <a href="https://leetcode.com/problems/valid-palindrome-ii/">Problem statement</a>
 */
class ValidPalindrome2 {
    fun validPalindrome(s: String): Boolean = TwoPointers().validPalindrome(s)

    /**
     * Scans inward and checks both possible deletions at the first mismatch.
     *
     * Time: O(n), where n is the length of the string.
     * Space: O(1).
     */
    class TwoPointers {
        fun validPalindrome(s: String): Boolean {
            var left = 0
            var right = s.lastIndex

            while (left < right) {
                if (s[left] != s[right]) {
                    return isPalindrome(s, left + 1, right) ||
                        isPalindrome(s, left, right - 1)
                }
                left++
                right--
            }

            return true
        }

        private fun isPalindrome(s: String, start: Int, end: Int): Boolean {
            var left = start
            var right = end

            while (left < right) {
                if (s[left] != s[right]) return false
                left++
                right--
            }

            return true
        }
    }
}
