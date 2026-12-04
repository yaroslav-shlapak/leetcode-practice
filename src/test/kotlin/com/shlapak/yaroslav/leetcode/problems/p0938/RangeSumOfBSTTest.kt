package com.shlapak.yaroslav.leetcode.problems.p0938

import com.shlapak.yaroslav.leetcode.common.TreeNode
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [RangeSumOfBST.DepthFirstSearch]. */
class RangeSumOfBSTTest : FreeSpec({
    val solution = RangeSumOfBST.DepthFirstSearch()
    fun node(value: Int, left: TreeNode? = null, right: TreeNode? = null) = TreeNode(value).apply {
        this.left = left
        this.right = right
    }

    "sums the official examples" {
        val first = node(10, node(5, node(3), node(7)), node(15, null, node(18)))
        val second = node(10, node(5, node(3, node(1)), node(7, node(6))),
            node(15, node(13), node(18)))
        solution.rangeSumBST(first, 7, 15) shouldBe 32
        solution.rangeSumBST(second, 6, 10) shouldBe 23
    }

    "includes both bounds and handles absent values and empty trees" {
        val root = node(10, node(5), node(15))
        solution.rangeSumBST(root, 5, 15) shouldBe 30
        solution.rangeSumBST(root, 10, 10) shouldBe 10
        solution.rangeSumBST(root, 6, 9) shouldBe 0
        solution.rangeSumBST(null, 1, 10) shouldBe 0
        root.left!!.`val` shouldBe 5
        root.right!!.`val` shouldBe 15
    }

    "handles a maximum-size skewed tree without recursion" {
        val root = node(1)
        var current = root
        for (value in 2..20_000) {
            val next = node(value)
            current.right = next
            current = next
        }
        solution.rangeSumBST(root, 1, 20_000) shouldBe 200_010_000
        solution.rangeSumBST(root, 19_999, 20_000) shouldBe 39_999
    }
})
