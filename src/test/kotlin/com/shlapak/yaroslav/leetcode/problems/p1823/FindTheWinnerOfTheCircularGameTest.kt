package com.shlapak.yaroslav.leetcode.problems.p1823

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [FindTheWinnerOfTheCircularGame.Recursion] and [FindTheWinnerOfTheCircularGame.Iterative]. */
class FindTheWinnerOfTheCircularGameTest : FreeSpec({
    val solutions = listOf(
        "recursion" to FindTheWinnerOfTheCircularGame.Recursion()::findTheWinner,
        "iterative" to FindTheWinnerOfTheCircularGame.Iterative()::findTheWinner,
    )

    for ((name, solution) in solutions) {
        name - {
            "official examples" {
                solution(5, 2) shouldBe 3
                solution(6, 5) shouldBe 1
            }

            "single friend and counting one at a time" {
                solution(1, 1) shouldBe 1
                solution(500, 1) shouldBe 500
            }

            "agrees with elimination simulation for small circles" {
                for (n in 1..30) {
                    for (k in 1..n) {
                        val friends = (1..n).toMutableList()
                        var index = 0
                        while (friends.size > 1) {
                            index = (index + k - 1) % friends.size
                            friends.removeAt(index)
                        }
                        solution(n, k) shouldBe friends.single()
                    }
                }
            }

            "maximum constraints" {
                solution(500, 500) shouldBe 69
            }
        }
    }
})
