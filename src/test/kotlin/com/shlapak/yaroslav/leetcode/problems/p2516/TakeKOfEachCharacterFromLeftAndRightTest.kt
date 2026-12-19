package com.shlapak.yaroslav.leetcode.problems.p2516

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [TakeKOfEachCharacterFromLeftAndRight.SlidingWindow] and [TakeKOfEachCharacterFromLeftAndRight.TwoPointers]. */
class TakeKOfEachCharacterFromLeftAndRightTest : FreeSpec({
    val implementations = mapOf(
        "counting window" to TakeKOfEachCharacterFromLeftAndRight.CountingWindow()::takeCharacters,
        "sliding window" to TakeKOfEachCharacterFromLeftAndRight.SlidingWindow()::takeCharacters,
        "two pointers" to TakeKOfEachCharacterFromLeftAndRight.TwoPointers()::takeCharacters,
    )

    for ((name, take) in implementations) name - {
        "handles examples and boundary cases" {
            take("aabaaaacaabc", 2) shouldBe 8
            take("a", 1) shouldBe -1
            take("aaabbccac", 2) shouldBe 7
            take("aaaa", 2) shouldBe -1
            take("a", 0) shouldBe 0
            take("abc", 1) shouldBe 3
            take("abcabc", 1) shouldBe 3
            take("aabbc", 2) shouldBe -1
        }

        "matches all choices of ends for small strings" {
            fun bruteForce(s: String, k: Int): Int {
                var best = s.length + 1
                for (left in 0..s.length) {
                    for (right in 0..s.length - left) {
                        val counts = IntArray(3)
                        for (i in 0 until left) counts[s[i] - 'a']++
                        for (i in s.length - right until s.length) counts[s[i] - 'a']++
                        if (counts.all { it >= k }) best = minOf(best, left + right)
                    }
                }
                return if (best > s.length) -1 else best
            }

            fun check(s: String) {
                if (s.isNotEmpty()) {
                    for (k in 0..s.length) take(s, k) shouldBe bruteForce(s, k)
                }
                if (s.length < 6) for (c in 'a'..'c') check(s + c)
            }
            check("")
        }
    }
})
