package com.shlapak.yaroslav.leetcode.problems.p0951

import com.shlapak.yaroslav.leetcode.common.TreeNode
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests both [FlipEquivalentBinaryTrees] approaches and their input assumptions. */
class FlipEquivalentBinaryTreesTest : FreeSpec({
    val recursive = FlipEquivalentBinaryTrees.RecursivePairing()
    val uniqueValues = FlipEquivalentBinaryTrees.UniqueValueDepthFirstSearch()
    val approaches = mapOf("recursive pairing" to recursive::flipEquiv, "unique values" to uniqueValues::flipEquiv)

    fun node(value: Int, left: TreeNode? = null, right: TreeNode? = null) = TreeNode(value).apply {
        this.left = left
        this.right = right
    }

    for ((name, flipEquiv) in approaches) {
        name - {
            "matches the example with flips at several levels" {
                val first = node(1, node(2, node(4), node(5, node(7), node(8))), node(3, node(6)))
                val second = node(1, node(3, right = node(6)), node(2, node(4), node(5, node(8), node(7))))
                flipEquiv(first, second) shouldBe true
            }

            "handles empty trees and different root values" {
                flipEquiv(null, null) shouldBe true
                flipEquiv(null, node(1)) shouldBe false
                flipEquiv(node(1), null) shouldBe false
                flipEquiv(node(1), node(2)) shouldBe false
            }

            "matches a single child on opposite sides" {
                flipEquiv(node(1, node(3)), node(1, right = node(3))) shouldBe true
            }

            "rejects different structure and different descendants" {
                flipEquiv(node(1, node(2, node(3))), node(1, node(2), node(3))) shouldBe false
                flipEquiv(node(1, node(2)), node(1, node(3))) shouldBe false
            }

            "does not retain a failure between calls" {
                flipEquiv(node(1), node(2)) shouldBe false
                flipEquiv(node(1), node(1)) shouldBe true
            }
        }
    }

    "recursive pairing tries the other arrangement when values repeat" {
        val first = node(1, node(2, node(3)), node(2, node(4)))
        val second = node(1, node(2, node(4)), node(2, node(3)))
        recursive.flipEquiv(first, second) shouldBe true
    }
})
