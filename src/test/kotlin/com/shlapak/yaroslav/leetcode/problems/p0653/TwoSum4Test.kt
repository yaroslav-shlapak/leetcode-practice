package com.shlapak.yaroslav.leetcode.problems.p0653

import com.shlapak.yaroslav.leetcode.common.TreeNode
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [TwoSum4.MySolution], [TwoSum4.Optimized], and [TwoSum4.BruteForce]. */
class TwoSum4Test : FreeSpec({
    val approaches = listOf(
        TwoSum4.MySolution()::findTarget,
        TwoSum4.Optimized()::findTarget,
        TwoSum4.BruteForce()::findTarget,
    )
    fun node(value: Int, left: TreeNode? = null, right: TreeNode? = null) = TreeNode(value).apply {
        this.left = left
        this.right = right
    }

    "finds pairs in the official examples" {
        val root = node(5, node(3, node(2), node(4)), node(6, null, node(7)))
        approaches.forEach { find ->
            find(root, 9) shouldBe true
            find(root, 28) shouldBe false
        }
    }

    "requires distinct nodes and handles negative values and empty trees" {
        val root = node(0, node(-3, node(-10), node(-1)), node(8))
        approaches.forEach { find ->
            find(node(3), 6) shouldBe false
            find(root, -11) shouldBe true
            find(root, 5) shouldBe true
            find(root, 16) shouldBe false
            find(null, 0) shouldBe false
        }
    }
})
