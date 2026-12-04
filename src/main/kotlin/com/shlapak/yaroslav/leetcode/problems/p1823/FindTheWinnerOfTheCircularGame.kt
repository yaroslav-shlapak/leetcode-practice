package com.shlapak.yaroslav.leetcode.problems.p1823

/**
 * LeetCode 1823: Find the Winner of the Circular Game.
 *
 * Finds the last friend remaining after repeatedly removing every kth friend.
 *
 * @see <a href="https://leetcode.com/problems/find-the-winner-of-the-circular-game/">Problem statement</a>
 */
class FindTheWinnerOfTheCircularGame {
    /**
     * Builds the zero-based winner from a circle of one friend up to size n.
     * Each additional friend shifts the previous winner by k positions.
     *
     * Time: O(n). Space: O(1).
     */
    class Iterative {
        fun findTheWinner(n: Int, k: Int): Int {
            var winner = 0
            for (size in 2..n) {
                winner = (winner + k) % size
            }
            return winner + 1
        }
    }

    /**
     * Solves the smaller circle recursively using zero-based positions. After the first
     * elimination, the next starting position is k positions from the old start, so
     * shifting the smaller circle's winner by k maps it back to the original circle.
     *
     * Time: O(n). Space: O(n) for the recursion stack.
     */
    class Recursion {
        fun findTheWinner(n: Int, k: Int): Int {
            fun winner(size: Int): Int {
                if (size == 1) return 0
                return (winner(size - 1) + k) % size
            }

            return winner(n) + 1
        }
    }
}
