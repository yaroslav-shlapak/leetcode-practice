package com.shlapak.yaroslav.leetcode.problems.p0785

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests all approaches, including every undirected graph with up to five vertices. */
class IsGraphBipartiteTest : FreeSpec({
    val solutions = listOf(
        "breadth-first search" to IsGraphBipartite.BreadthFirstSearch()::isBipartite,
        "two sets" to IsGraphBipartite.TwoSets()::isBipartite,
        "depth-first search" to IsGraphBipartite.DepthFirstSearch()::isBipartite,
        "union find" to IsGraphBipartite.UnionFind()::isBipartite,
    )

    solutions.forEach { (name, solution) ->
        name - {
            "official examples" {
                solution(arrayOf(intArrayOf(1, 2, 3), intArrayOf(0, 2), intArrayOf(0, 1, 3), intArrayOf(0, 2))) shouldBe false
                solution(arrayOf(intArrayOf(1, 3), intArrayOf(0, 2), intArrayOf(1, 3), intArrayOf(0, 2))) shouldBe true
            }

            "isolated vertices and disconnected components" {
                solution(arrayOf(intArrayOf(), intArrayOf(2), intArrayOf(1), intArrayOf())) shouldBe true
                solution(arrayOf(intArrayOf(1), intArrayOf(0), intArrayOf(3, 4), intArrayOf(2, 4), intArrayOf(2, 3))) shouldBe false
            }

            "components whose vertex indices are interleaved" {
                solution(arrayOf(intArrayOf(3), intArrayOf(2), intArrayOf(1, 3), intArrayOf(0, 2))) shouldBe true
            }

            "matches exhaustive partition search for small undirected graphs" {
                for (n in 1..5) {
                    val edges = (0 until n).flatMap { a -> (a + 1 until n).map { b -> a to b } }
                    for (mask in 0 until (1 shl edges.size)) {
                        val selected = edges.filterIndexed { index, _ -> mask and (1 shl index) != 0 }
                        val graph = Array(n) { node ->
                            selected.mapNotNull { (a, b) ->
                                when (node) { a -> b; b -> a; else -> null }
                            }.toIntArray()
                        }
                        val expected = (0 until (1 shl n)).any { partition ->
                            selected.all { (a, b) -> (partition shr a and 1) != (partition shr b and 1) }
                        }
                        solution(graph) shouldBe expected
                    }
                }
            }
        }
    }
})
