package com.shlapak.yaroslav.leetcode.problems.p0979

import com.shlapak.yaroslav.leetcode.common.TreeNode
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [DistributeCoinsInBinaryTree.DepthFirstSearch]. */
class DistributeCoinsInBinaryTreeTest : FreeSpec({
    val solution = DistributeCoinsInBinaryTree.DepthFirstSearch()

    fun node(value: Int, left: TreeNode? = null, right: TreeNode? = null) = TreeNode(value).apply {
        this.left = left
        this.right = right
    }

    "handles the examples and transfers between sibling subtrees" {
        solution.distributeCoins(node(3, node(0), node(0))) shouldBe 2
        solution.distributeCoins(node(0, node(3), node(0))) shouldBe 3
        solution.distributeCoins(node(1, node(0), node(2))) shouldBe 2
    }

    "handles balanced and single-node trees" {
        solution.distributeCoins(node(1)) shouldBe 0
        solution.distributeCoins(node(1, node(1), node(1))) shouldBe 0
    }

    "counts coins crossing several edges in a skewed tree" {
        solution.distributeCoins(node(0, node(0, node(0, node(4))))) shouldBe 6
    }

    "preserves the tree and does not retain moves between calls" {
        val left = node(0)
        val right = node(0)
        val root = node(3, left, right)
        solution.distributeCoins(root) shouldBe 2
        solution.distributeCoins(root) shouldBe 2
        solution.distributeCoins(node(1)) shouldBe 0
        root.`val` shouldBe 3
        root.left shouldBe left
        root.right shouldBe right
        left.`val` shouldBe 0
        right.`val` shouldBe 0
    }
})
