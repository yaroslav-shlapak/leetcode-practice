package com.shlapak.yaroslav.leetcode.problems.p0680

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [ValidPalindrome2.TwoPointers] across both deletion choices. */
class ValidPalindrome2Test : FreeSpec({
    val solution = ValidPalindrome2.TwoPointers()
    val cases = listOf(
        Triple("already a palindrome", "aba", true),
        Triple("either middle character can be deleted", "abca", true),
        Triple("one deletion is insufficient", "abc", false),
        Triple("only deleting the left character works", "babba", true),
        Triple("only deleting the right character works", "abbab", true),
        Triple("single character", "a", true),
        Triple("two different characters", "ab", true),
        Triple("maximum length", "a".repeat(50_000) + "b" + "a".repeat(49_999), true),
    )

    cases.forEach { (name, input, expected) ->
        name {
            solution.validPalindrome(input) shouldBe expected
        }
    }
})
