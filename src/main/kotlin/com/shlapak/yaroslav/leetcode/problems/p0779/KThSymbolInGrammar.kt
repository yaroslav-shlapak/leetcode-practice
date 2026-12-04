package com.shlapak.yaroslav.leetcode.problems.p0779

/**
 * LeetCode 779: K-th Symbol in Grammar.
 *
 * Finds the indexed symbol in a row formed by repeatedly replacing 0 with 01 and 1 with 10.
 *
 * @see <a href="https://leetcode.com/problems/k-th-symbol-in-grammar/">Problem statement</a>
 */
class KThSymbolInGrammar {
    /**
     * Walks from the requested position to the first symbol, counting each even-positioned
     * child that flips its parent. An odd number of flips yields 1.
     *
     * Time: O(log k). Space: O(1).
     */
    class IterativeFlipCount {
        fun kthGrammar(n: Int, k: Int): Int {
            var position = k
            var flips = 0

            while (position > 1) {
                if (position % 2 == 0) {
                    flips++
                }
                position = (position + 1) / 2
            }

            // The first symbol is 0. Each flip changes 0 to 1 or 1 to 0.
            return flips % 2
        }
    }

    /**
     * Counts how often an even-positioned child flips its parent while tracing back to
     * the first symbol, which is 0. An odd number of flips yields 1.
     *
     * Time: O(log k). Space: O(log k) for the recursion stack.
     */
    class RecursiveFlipCount {
        fun kthGrammar(n: Int, k: Int): Int {
            fun countFlips(position: Int, flips: Int): Int {
                if (position == 1) return flips % 2

                val nextFlips = if (position % 2 == 0) flips + 1 else flips
                return countFlips((position + 1) / 2, nextFlips)
            }

            return countFlips(k, 0)
        }
    }

    /**
     * Traces the symbol to its parent in the preceding row. The first child equals its
     * parent, while the second child flips it.
     *
     * Time: O(n). Space: O(n) for the recursion stack.
     */
    class Recursion {
        fun kthGrammar(n: Int, k: Int): Int {
            if (n == 1) return 0

            val parent = kthGrammar(n - 1, (k + 1) / 2)
            return if (k % 2 == 1) parent else 1 - parent
        }
    }

    /**
     * Each right child flips its parent, so the answer is the parity of the set bits in
     * the zero-based position. The row only limits the valid range of k.
     *
     * Time: O(log k). Space: O(1).
     */
    class BitParity {
        fun kthGrammar(n: Int, k: Int): Int {
            var position = k - 1
            var symbol = 0
            while (position != 0) {
                symbol = symbol xor (position and 1)
                position = position ushr 1
            }
            return symbol
        }
    }
}
