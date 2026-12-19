package com.shlapak.yaroslav.leetcode.problems.p1235

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests the dynamic programming and heap approaches in [MaximumProfitInJobScheduling]. */
class MaximumProfitInJobSchedulingTest : FreeSpec({
    data class Case(val name: String, val starts: List<Int>, val ends: List<Int>, val profits: List<Int>, val expected: Int)

    val cases = listOf(
        Case("first example", listOf(1, 2, 3, 3), listOf(3, 4, 5, 6), listOf(50, 10, 40, 70), 120),
        Case("second example", listOf(1, 2, 3, 4, 6), listOf(3, 5, 10, 6, 9), listOf(20, 20, 100, 70, 60), 150),
        Case("third example", listOf(1, 1, 1), listOf(2, 3, 4), listOf(5, 6, 4), 6),
        Case("touching jobs beat greedy choice", listOf(1, 2, 3), listOf(3, 5, 6), listOf(40, 60, 50), 90),
        Case("single job", listOf(1), listOf(2), listOf(7), 7),
        Case("same end times and unsorted input", listOf(4, 1, 2, 3), listOf(5, 4, 4, 4), listOf(10, 5, 30, 20), 40),
        Case("best schedule remains in heap", listOf(1, 2, 3), listOf(10, 4, 5), listOf(100, 10, 20), 100)
    )

    cases.forEach { case ->
        case.name {
            val approaches = listOf<(IntArray, IntArray, IntArray) -> Int>(
                MaximumProfitInJobScheduling.DynamicProgrammingLinearSearch()::jobScheduling,
                MaximumProfitInJobScheduling.DynamicProgrammingBinarySearch()::jobScheduling,
                MaximumProfitInJobScheduling.PriorityQueueSweep()::jobScheduling
            )
            approaches.forEach { solve ->
                val starts = case.starts.toIntArray()
                val ends = case.ends.toIntArray()
                val profits = case.profits.toIntArray()
                solve(starts, ends, profits) shouldBe case.expected
                starts.toList() shouldBe case.starts
                ends.toList() shouldBe case.ends
                profits.toList() shouldBe case.profits
            }
        }
    }

    "greedy by individual profit misses a more profitable combination" {
        val starts = intArrayOf(1, 2, 3)
        val ends = intArrayOf(3, 5, 6)
        val profits = intArrayOf(40, 60, 50)

        MaximumProfitInJobScheduling.GreedyByProfitIncorrect()
            .jobScheduling(starts, ends, profits) shouldBe 60
        MaximumProfitInJobScheduling.DynamicProgrammingLinearSearch()
            .jobScheduling(starts, ends, profits) shouldBe 90
    }
})
