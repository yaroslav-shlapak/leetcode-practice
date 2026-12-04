package com.shlapak.yaroslav.leetcode.problems.p0912

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests ordering and input mutation for [SortAnArray.MergeSort] and [SortAnArray.HeapSort]. */
class SortAnArrayTest : FreeSpec({
    val approaches = listOf(
        "merge sort" to SortAnArray.MergeSort()::sortArray,
        "heap sort" to SortAnArray.HeapSort()::sortArray,
    )

    for ((name, sortArray) in approaches) {
        name - {
            fun checkSort(nums: IntArray, expected: IntArray) {
                val result = sortArray(nums)

                (result === nums) shouldBe true
                nums shouldBe expected
            }

            "official examples" {
                checkSort(intArrayOf(5, 2, 3, 1), intArrayOf(1, 2, 3, 5))
                checkSort(intArrayOf(5, 1, 1, 2, 0, 0), intArrayOf(0, 0, 1, 1, 2, 5))
            }

            "single element and equal elements" {
                checkSort(intArrayOf(42), intArrayOf(42))
                checkSort(intArrayOf(-3, -3, -3), intArrayOf(-3, -3, -3))
            }

            "already sorted values at the constraint boundaries" {
                checkSort(intArrayOf(-50_000, -2, 0, 50_000), intArrayOf(-50_000, -2, 0, 50_000))
            }

            "descending array at the maximum supported size" {
                val size = 50_000
                checkSort(IntArray(size) { -it }, IntArray(size) { it - size + 1 })
            }
        }
    }
})
