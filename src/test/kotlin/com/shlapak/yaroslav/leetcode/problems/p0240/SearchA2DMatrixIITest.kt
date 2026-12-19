package com.shlapak.yaroslav.leetcode.problems.p0240

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [SearchA2DMatrixII.StaircaseSearch]. */
class SearchA2DMatrixIITest : FreeSpec({
    val search = SearchA2DMatrixII.StaircaseSearch()
    val example = arrayOf(
        intArrayOf(1, 4, 7, 11, 15),
        intArrayOf(2, 5, 8, 12, 19),
        intArrayOf(3, 6, 9, 16, 22),
        intArrayOf(10, 13, 14, 17, 24),
        intArrayOf(18, 21, 23, 26, 30),
    )

    "finds and misses the targets from the examples" {
        search.searchMatrix(example, 5) shouldBe true
        search.searchMatrix(example, 20) shouldBe false
    }

    "handles one cell, one row and one column" {
        search.searchMatrix(arrayOf(intArrayOf(1)), 1) shouldBe true
        search.searchMatrix(arrayOf(intArrayOf(1)), 0) shouldBe false
        search.searchMatrix(arrayOf(intArrayOf(1, 3, 5)), 3) shouldBe true
        search.searchMatrix(arrayOf(intArrayOf(1, 3, 5)), 4) shouldBe false
        search.searchMatrix(arrayOf(intArrayOf(1), intArrayOf(3), intArrayOf(5)), 5) shouldBe true
        search.searchMatrix(arrayOf(intArrayOf(1), intArrayOf(3), intArrayOf(5)), 2) shouldBe false
    }

    "handles overlapping rows, duplicates and values outside the matrix" {
        val matrix = arrayOf(intArrayOf(-5, 2, 2), intArrayOf(-3, 2, 4), intArrayOf(0, 3, 8))
        search.searchMatrix(matrix, -3) shouldBe true
        search.searchMatrix(matrix, 2) shouldBe true
        search.searchMatrix(matrix, 8) shouldBe true
        search.searchMatrix(matrix, 1) shouldBe false
        search.searchMatrix(matrix, -6) shouldBe false
        search.searchMatrix(matrix, 9) shouldBe false
        matrix.map { it.toList() } shouldBe listOf(listOf(-5, 2, 2), listOf(-3, 2, 4), listOf(0, 3, 8))
    }
})
