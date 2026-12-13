package com.shlapak.yaroslav.leetcode.problems.p1657

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/**
 * Tests [DetermineIfTwoStringsAreClose.FrequencySorting] and
 * [DetermineIfTwoStringsAreClose.CharacterSets] against the same examples and edge cases.
 */
class DetermineIfTwoStringsAreCloseTest : FreeSpec({
    val approaches = listOf(
        "FrequencySorting" to DetermineIfTwoStringsAreClose.FrequencySorting()::closeStrings,
        "CharacterSets" to DetermineIfTwoStringsAreClose.CharacterSets()::closeStrings,
    )

    for ((approach, closeStrings) in approaches) {
        approach - {
            "accepts a position permutation" {
                closeStrings("abc", "bca") shouldBe true
            }

            "rejects different lengths" {
                closeStrings("a", "aa") shouldBe false
            }

            "accepts letter exchanges and position swaps" {
                closeStrings("cabbba", "abbccc") shouldBe true
            }

            "rejects different letters with matching sorted counts" {
                closeStrings("aab", "aac") shouldBe false
            }

            "rejects different multiplicities of the same distinct counts" {
                closeStrings("abcccdddee", "abbccddeee") shouldBe false
            }

            "accepts exchanging frequencies in maximum-length strings" {
                val repeated = 99_999
                closeStrings("a".repeat(repeated) + "z", "z".repeat(repeated) + "a") shouldBe true
            }
        }
    }
})
