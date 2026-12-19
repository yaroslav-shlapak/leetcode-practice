package com.shlapak.yaroslav.leetcode.problems.p2516

/**
 * LeetCode 2516: Take K of Each Character From Left and Right.
 *
 * Finds the fewest characters to take from the ends to collect at least k of each letter.
 *
 * @see <a href="https://leetcode.com/problems/take-k-of-each-character-from-left-and-right/">Problem statement</a>
 */
class TakeKOfEachCharacterFromLeftAndRight {
    class CountingWindow {
        /**
         * Tracks counts outside the window [l, r]. The longest window whose outside
         * contains at least [k] of each character leaves the fewest characters to take.
         *
         * Time: O(n), where n is the length of [s].
         * Space: O(1), since the map contains only three characters.
         */
        fun takeCharacters(s: String, k: Int): Int {
            if (s.length / 3 < k) return -1

            val map = mutableMapOf<Char, Int>()
            for (i in s.indices) {
                map[s[i]] = (map[s[i]] ?: 0) + 1
            }

            val symbols = listOf('a', 'b', 'c')
            fun hasAllSymbols(): Boolean = symbols.all { (map[it] ?: 0) >= k }
            if (!hasAllSymbols()) return -1

            var l = 0
            var longest = 0
            for (r in s.indices) {
                // Move s[r] from the taken characters into the middle window.
                map[s[r]] = map.getValue(s[r]) - 1
                while (!hasAllSymbols()) {
                    // Take s[l] again to restore the required outside counts.
                    map[s[l]] = map.getValue(s[l]) + 1
                    l++
                }
                longest = maxOf(longest, r - l + 1)
            }
            return s.length - longest
        }
    }

    class TwoPointers {
        /**
         * Counts the taken characters, replacing a valid prefix one character at a time
         * with a suffix. For each prefix, takes only as much of the suffix as needed.
         * Returns -1 if [s] contains fewer than [k] of any letter.
         *
         * Time: O(n), where n is the length of [s].
         * Space: O(1).
         */
        fun takeCharacters(s: String, k: Int): Int {
            val counts = IntArray(3)
            fun hasAllSymbols(): Boolean = counts.all { it >= k }

            var left = 0
            while (left < s.length && !hasAllSymbols()) {
                counts[s[left] - 'a']++
                left++
            }
            if (!hasAllSymbols()) return -1

            var answer = left
            var right = s.lastIndex
            while (left > 0) {
                left--
                counts[s[left] - 'a']--

                while (right >= left && !hasAllSymbols()) {
                    counts[s[right] - 'a']++
                    right--
                }

                if (hasAllSymbols()) {
                    val takenFromRight = s.lastIndex - right
                    answer = minOf(answer, left + takenFromRight)
                }
            }
            return answer
        }
    }

    class SlidingWindow {
        /**
         * Keeps the longest middle window with at least [k] of each letter outside it.
         * Returns -1 if the whole string does not contain enough of any letter.
         *
         * Time: O(n), where n is the length of [s].
         * Space: O(1).
         */
        fun takeCharacters(s: String, k: Int): Int {
            val outside = IntArray(3)
            for (character in s) outside[character - 'a']++
            if (outside.any { it < k }) return -1

            var left = 0
            var longest = 0
            for (right in s.indices) {
                val index = s[right] - 'a'
                outside[index]--
                while (outside[index] < k) {
                    outside[s[left] - 'a']++
                    left++
                }
                longest = maxOf(longest, right - left + 1)
            }
            return s.length - longest
        }
    }
}
