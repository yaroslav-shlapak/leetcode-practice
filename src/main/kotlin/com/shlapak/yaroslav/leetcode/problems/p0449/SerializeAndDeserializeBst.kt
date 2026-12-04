package com.shlapak.yaroslav.leetcode.problems.p0449

import com.shlapak.yaroslav.leetcode.common.TreeNode

/**
 * LeetCode 449: Serialize and Deserialize BST.
 *
 * Encodes a binary search tree as a string and reconstructs its original shape.
 *
 * @see <a href="https://leetcode.com/problems/serialize-and-deserialize-bst/">Problem statement</a>
 */
class SerializeAndDeserializeBst {
    /**
     * Stores preorder values without null markers. The BST's distinct values determine where
     * each left subtree ends; a stack of ancestors reconstructs the tree iteratively.
     * The input tree is not modified, and deserialization expects output from serialize.
     *
     * Time: O(n) for n nodes (node values have bounded width under the problem constraints).
     * Space: O(n) including the encoded string or returned tree and traversal stack.
     */
    class PreorderStack {
        fun serialize(root: TreeNode?): String {
            if (root == null) return ""
            val stack = ArrayDeque<TreeNode>()
            val result = StringBuilder()
            stack.addLast(root)
            while (stack.isNotEmpty()) {
                val node = stack.removeLast()
                if (result.isNotEmpty()) result.append(',')
                result.append(node.`val`)
                node.right?.let { stack.addLast(it) }
                node.left?.let { stack.addLast(it) }
            }
            return result.toString()
        }

        fun deserialize(data: String): TreeNode? {
            if (data.isEmpty()) return null
            val values = data.split(',')
            val root = TreeNode(values[0].toInt())
            val ancestors = ArrayDeque<TreeNode>()
            ancestors.addLast(root)
            for (i in 1 until values.size) {
                val node = TreeNode(values[i].toInt())
                if (node.`val` < ancestors.last().`val`) {
                    ancestors.last().left = node
                } else {
                    var parent = ancestors.removeLast()
                    while (ancestors.isNotEmpty() && node.`val` > ancestors.last().`val`) {
                        parent = ancestors.removeLast()
                    }
                    parent.right = node
                }
                ancestors.addLast(node)
            }
            return root
        }
    }
}
