package com.shlapak.yaroslav.leetcode.problems.p1008

import com.shlapak.yaroslav.leetcode.common.TreeNode
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [ConstructBinarySearchTreeFromPreorderTraversal.Bounds]. */
class ConstructBinarySearchTreeFromPreorderTraversalTest : FreeSpec({
    val solution = ConstructBinarySearchTreeFromPreorderTraversal.Bounds()

    "constructs the example and preserves the input" {
        val input = intArrayOf(8, 5, 1, 7, 10, 12)
        val original = input.copyOf()
        solution.bstFromPreorder(input).shape() shouldBe "8(5(1(#,#),7(#,#)),10(#,12(#,#)))"
        input shouldBe original
    }

    "constructs the second example and a single node" {
        solution.bstFromPreorder(intArrayOf(1, 3)).shape() shouldBe "1(#,3(#,#))"
        solution.bstFromPreorder(intArrayOf(1)).shape() shouldBe "1(#,#)"
    }

    "respects ancestor bounds when returning from a subtree" {
        solution.bstFromPreorder(intArrayOf(8, 5, 1, 7, 6, 10, 9)).shape() shouldBe
            "8(5(1(#,#),7(6(#,#),#)),10(9(#,#),#))"
    }

    "handles skewed trees and repeated calls" {
        solution.bstFromPreorder(intArrayOf(1, 2, 3)).shape() shouldBe "1(#,2(#,3(#,#)))"
        solution.bstFromPreorder(intArrayOf(3, 2, 1)).shape() shouldBe "3(2(1(#,#),#),#)"
        solution.bstFromPreorder(intArrayOf()).shape() shouldBe "#"
    }

    "handles integer extremes without sentinel collisions" {
        solution.bstFromPreorder(intArrayOf(0, Int.MIN_VALUE, Int.MAX_VALUE)).shape() shouldBe
            "0(-2147483648(#,#),2147483647(#,#))"
    }
})

private fun TreeNode?.shape(): String =
    if (this == null) "#" else "${`val`}(${left.shape()},${right.shape()})"
