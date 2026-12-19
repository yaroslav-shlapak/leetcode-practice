package com.shlapak.yaroslav.leetcode.problems.p0240

/**
 * LeetCode 240: Search a 2D Matrix II.
 *
 * Finds a target in a matrix whose rows and columns are sorted in ascending order.
 *
 * @see <a href="https://leetcode.com/problems/search-a-2d-matrix-ii/">Problem statement</a>
 */
class SearchA2DMatrixII {
    /**
     * Starts at the top-right corner. A value larger than the target eliminates its column;
     * a smaller value eliminates its row. The rectangular input matrix is not modified.
     *
     * Time: O(m + n) for m rows and n columns.
     * Space: O(1).
     */
    class StaircaseSearch {
        fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
            var row = 0
            var column = matrix[0].lastIndex
            while (row < matrix.size && column >= 0) {
                when {
                    matrix[row][column] == target -> return true
                    matrix[row][column] > target -> column--
                    else -> row++
                }
            }
            return false
        }
    }
}
