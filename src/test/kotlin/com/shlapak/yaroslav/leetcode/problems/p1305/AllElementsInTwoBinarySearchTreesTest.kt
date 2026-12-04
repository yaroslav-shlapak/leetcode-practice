package com.shlapak.yaroslav.leetcode.problems.p1305

import com.shlapak.yaroslav.leetcode.common.TreeNode
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [AllElementsInTwoBinarySearchTrees.InOrderMerge]. */
class AllElementsInTwoBinarySearchTreesTest : FreeSpec({
    val solution = AllElementsInTwoBinarySearchTrees.InOrderMerge()
    fun node(value: Int, left: TreeNode? = null, right: TreeNode? = null) = TreeNode(value).apply {
        this.left = left
        this.right = right
    }

    "merges the official examples with duplicates" {
        solution.getAllElements(node(2, node(1), node(4)), node(1, node(0), node(3))) shouldBe
            listOf(0, 1, 1, 2, 3, 4)
        solution.getAllElements(node(1, right = node(8)), node(8, node(1))) shouldBe
            listOf(1, 1, 8, 8)
    }

    "handles empty trees, negative values, and preserves inputs" {
        val root = node(0, node(-100_000), node(100_000))
        solution.getAllElements(null, null) shouldBe emptyList()
        solution.getAllElements(root, null) shouldBe listOf(-100_000, 0, 100_000)
        solution.getAllElements(null, root) shouldBe listOf(-100_000, 0, 100_000)
        root.left!!.`val` shouldBe -100_000
        root.right!!.`val` shouldBe 100_000
    }

    "handles maximum-size skewed trees" {
        val leftRoot = node(4999)
        val rightRoot = node(5000)
        var left = leftRoot
        var right = rightRoot
        for (value in 4998 downTo 0) {
            left.left = node(value)
            left = left.left!!
            right.right = node(9999 - value)
            right = right.right!!
        }
        solution.getAllElements(leftRoot, rightRoot) shouldBe (0..9999).toList()
    }
})
