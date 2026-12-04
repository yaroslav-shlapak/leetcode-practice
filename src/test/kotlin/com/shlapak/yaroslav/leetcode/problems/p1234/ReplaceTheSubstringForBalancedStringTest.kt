package com.shlapak.yaroslav.leetcode.problems.p1234

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [ReplaceTheSubstringForBalancedString.BruteForce] and [ReplaceTheSubstringForBalancedString.SlidingWindow]. */
class ReplaceTheSubstringForBalancedStringTest : FreeSpec({
    val approaches = listOf(
        "brute force" to ReplaceTheSubstringForBalancedString.BruteForce()::balancedString,
        "sliding window" to ReplaceTheSubstringForBalancedString.SlidingWindow()::balancedString
    )

    for ((name, solve) in approaches) {
        name - {
            "handles the examples and an already balanced string" {
                solve("QWER") shouldBe 0
                solve("QQWE") shouldBe 1
                solve("QQQW") shouldBe 2
                solve("QQQQ") shouldBe 3
            }

            "finds windows with multiple excess characters and intervening characters" {
                solve("WQWRQQQW") shouldBe 3
                solve("QQQWEERR") shouldBe 1
                solve("QQWQWRRR") shouldBe 3
            }
        }
    }

    "handles a maximum-size uniform string" {
        ReplaceTheSubstringForBalancedString.SlidingWindow().balancedString("Q".repeat(100_000)) shouldBe 75_000
    }

    "agrees with brute force for all strings of length eight" {
        val brute = ReplaceTheSubstringForBalancedString.BruteForce()
        val optimal = ReplaceTheSubstringForBalancedString.SlidingWindow()
        val letters = "QWER"
        for (encoded in 0 until (1 shl 16)) {
            val s = CharArray(8) { index -> letters[(encoded shr (index * 2)) and 3] }.concatToString()
            optimal.balancedString(s) shouldBe brute.balancedString(s)
        }
    }
})
