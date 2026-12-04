package com.shlapak.yaroslav.leetcode.problems.p0449

import com.shlapak.yaroslav.leetcode.common.TreeNode
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Tests [SerializeAndDeserializeBst.PreorderStack] with varied BST shapes. */
class SerializeAndDeserializeBstTest : FreeSpec({
    val codec = SerializeAndDeserializeBst.PreorderStack()

    "round trips the examples and handles reuse" {
        val root = TreeNode(2).apply { left = TreeNode(1); right = TreeNode(3) }
        codec.serialize(root) shouldBe "2,1,3"
        val copy = requireNotNull(codec.deserialize(codec.serialize(root)))
        copy.`val` shouldBe 2
        copy.left?.`val` shouldBe 1
        copy.right?.`val` shouldBe 3
        codec.serialize(null) shouldBe ""
        codec.deserialize("") shouldBe null
        codec.serialize(codec.deserialize("0")) shouldBe "0"
    }

    "restores nested subtrees after crossing several ancestors" {
        val copy = requireNotNull(codec.deserialize("8,3,1,6,4,7,10,9,14,13"))
        copy.left?.right?.left?.`val` shouldBe 4
        copy.left?.right?.right?.`val` shouldBe 7
        copy.right?.left?.`val` shouldBe 9
        copy.right?.right?.left?.`val` shouldBe 13
        codec.serialize(copy) shouldBe "8,3,1,6,4,7,10,9,14,13"
    }

    "handles maximum length chains in both directions" {
        for (ascending in listOf(true, false)) {
            val values = if (ascending) (0 until 10000).toList() else (0 until 10000).reversed().toList()
            val encoded = values.joinToString(",")
            var node = codec.deserialize(encoded)
            codec.serialize(node) shouldBe encoded
            for (value in values) {
                val current = requireNotNull(node)
                current.`val` shouldBe value
                if (ascending) current.left shouldBe null else current.right shouldBe null
                node = if (ascending) current.right else current.left
            }
            node shouldBe null
        }
    }
})
