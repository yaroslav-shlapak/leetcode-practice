package com.shlapak.yaroslav.leetcode.problems.p0658

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/**
 * Tests [FindKClosestElements.BinarySearchAndTwoPointers], [FindKClosestElements.BinarySearchWindowStart],
 * [FindKClosestElements.BoundedValueHeap], [FindKClosestElements.BoundedPairHeap],
 * [FindKClosestElements.BoundedPairHeapWithComparator] and [FindKClosestElements.UnboundedPairHeap].
 */
class FindKClosestElementsTest : FreeSpec({
    val implementations = mapOf<String, (IntArray, Int, Int) -> List<Int>>(
        "binary search and two pointers" to FindKClosestElements.BinarySearchAndTwoPointers()::findClosestElements,
        "binary search for window start" to FindKClosestElements.BinarySearchWindowStart()::findClosestElements,
        "bounded value heap" to FindKClosestElements.BoundedValueHeap()::findClosestElements,
        "bounded pair heap" to FindKClosestElements.BoundedPairHeap()::findClosestElements,
        "bounded pair heap with chained comparator" to FindKClosestElements.BoundedPairHeapWithComparator()::findClosestElements,
        "unbounded pair heap" to FindKClosestElements.UnboundedPairHeap()::findClosestElements,
    )

    for ((name, find) in implementations) name - {
        "handles the examples" {
            find(intArrayOf(1, 2, 3, 4, 5), 4, 3) shouldBe listOf(1, 2, 3, 4)
            find(intArrayOf(1, 1, 2, 3, 4, 5), 4, -1) shouldBe listOf(1, 1, 2, 3)
        }

        "handles missing targets and equal distances" {
            find(intArrayOf(1, 3, 5, 8), 2, 6) shouldBe listOf(5, 8)
            find(intArrayOf(1, 3, 5, 8), 1, 4) shouldBe listOf(3)
        }

        "handles boundaries and duplicate values" {
            find(intArrayOf(1, 2, 3, 4, 5), 3, 10) shouldBe listOf(3, 4, 5)
            find(intArrayOf(-2, -2, 0, 0, 2, 2), 4, 0) shouldBe listOf(-2, -2, 0, 0)
            find(intArrayOf(7), 1, -10_000) shouldBe listOf(7)
            find(intArrayOf(-10_000, 0, 10_000), 3, 10_000) shouldBe listOf(-10_000, 0, 10_000)
        }

        "returns all selected values in order without changing the array" {
            val arr = intArrayOf(1, 1, 2, 4, 5)
            find(arr, 3, 3) shouldBe listOf(1, 2, 4)
            arr.toList() shouldBe listOf(1, 1, 2, 4, 5)
        }
    }
})
