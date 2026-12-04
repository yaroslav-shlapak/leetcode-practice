package com.shlapak.yaroslav.leetcode.problems.p0395

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [LongestSubstringWithAtLeastKRepeatingCharacters.DivideAndConquer]. */
class LongestSubstringWithAtLeastKRepeatingCharactersTest : FreeSpec({
    val solution = LongestSubstringWithAtLeastKRepeatingCharacters.DivideAndConquer()

    "matches the examples" {
        solution.longestSubstring("aaabb", 3) shouldBe 3
        solution.longestSubstring("ababbc", 2) shouldBe 5
    }

    "returns the whole string when every letter meets the threshold" {
        solution.longestSubstring("abc", 1) shouldBe 3
        solution.longestSubstring("aabbcc", 2) shouldBe 6
    }

    "returns zero when no substring can meet the threshold" {
        solution.longestSubstring("abc", 2) shouldBe 0
        solution.longestSubstring("aaa", 4) shouldBe 0
    }

    "recounts letters after splitting a range" {
        solution.longestSubstring("aaabxbbbccc", 3) shouldBe 6
    }

    "splits at every occurrence of an infrequent letter" {
        solution.longestSubstring("aaaabaaabaaaaa", 3) shouldBe 5
    }

    "handles many consecutive split points in a maximum-length string" {
        solution.longestSubstring("a".repeat(4_999) + "b".repeat(4_999) + "cc", 5_000) shouldBe 0
    }
})
