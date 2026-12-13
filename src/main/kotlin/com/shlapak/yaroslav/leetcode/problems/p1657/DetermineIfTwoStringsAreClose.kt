package com.shlapak.yaroslav.leetcode.problems.p1657

/**
 * LeetCode 1657: Determine if Two Strings Are Close.
 *
 * Checks whether two strings can be made equal by swapping positions and exchanging letters
 * throughout a string.
 *
 * @see <a href="https://leetcode.com/problems/determine-if-two-strings-are-close/">Problem statement</a>
 */
class DetermineIfTwoStringsAreClose {
    /**
     * Swapping positions preserves all counts. Exchanging two present letters swaps their counts
     * while preserving the set of letters. If both strings have the same letters and sorted
     * counts, letter exchanges can align the counts and position swaps can align the order.
     *
     * Time: O(n) for equal-length strings of length n, including sorting two 26-entry arrays.
     * Space: O(1) for the fixed lowercase English alphabet.
     */
    class FrequencySorting {
        fun closeStrings(word1: String, word2: String): Boolean {
            if (word1.length != word2.length) return false

            val firstCounts = IntArray(26)
            val secondCounts = IntArray(26)
            for (index in word1.indices) {
                firstCounts[word1[index] - 'a']++
                secondCounts[word2[index] - 'a']++
            }

            for (letter in firstCounts.indices) {
                if ((firstCounts[letter] == 0) != (secondCounts[letter] == 0)) return false
            }

            firstCounts.sort()
            secondCounts.sort()
            return firstCounts.contentEquals(secondCounts)
        }
    }

    /**
     * Compares sets of letters before counting and sorting their frequencies.
     * Matching letter sets require another pass over both words to build the counts.
     *
     * Time: O(n) for equal-length strings of length n.
     * Space: O(1) because each set and frequency array is bounded by the 26-letter alphabet.
     */
    class CharacterSets {
        fun closeStrings(word1: String, word2: String): Boolean {
            if (word1.length != word2.length) return false
            if (word1.toSet() != word2.toSet()) return false

            val firstCounts = IntArray(26)
            val secondCounts = IntArray(26)
            for (index in word1.indices) {
                firstCounts[word1[index] - 'a']++
                secondCounts[word2[index] - 'a']++
            }

            firstCounts.sort()
            secondCounts.sort()
            return firstCounts.contentEquals(secondCounts)
        }
    }
}
