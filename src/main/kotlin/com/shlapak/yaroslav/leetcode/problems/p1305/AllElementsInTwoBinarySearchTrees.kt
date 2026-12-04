package com.shlapak.yaroslav.leetcode.problems.p1305

import com.shlapak.yaroslav.leetcode.common.TreeNode
import java.util.ArrayDeque

/**
 * LeetCode 1305: All Elements in Two Binary Search Trees.
 *
 * Returns all values from two binary search trees in ascending order.
 *
 * @see <a href="https://leetcode.com/problems/all-elements-in-two-binary-search-trees/">Problem statement</a>
 */
class AllElementsInTwoBinarySearchTrees {
    /**
     * Merges two iterative in-order traversals without modifying either tree.
     *
     * Time: O(n + m), where n and m are the node counts.
     * Space: O(h1 + h2) for the traversal stacks, excluding the O(n + m) result.
     */
    class InOrderMerge {
        fun getAllElements(root1: TreeNode?, root2: TreeNode?): List<Int> {
            val first = ArrayDeque<TreeNode>()
            val second = ArrayDeque<TreeNode>()
            val result = mutableListOf<Int>()

            fun pushLeft(node: TreeNode?, stack: ArrayDeque<TreeNode>) {
                var current = node
                while (current != null) {
                    stack.addLast(current)
                    current = current.left
                }
            }

            pushLeft(root1, first)
            pushLeft(root2, second)
            while (first.isNotEmpty() || second.isNotEmpty()) {
                val stack = if (second.isEmpty() ||
                    (first.isNotEmpty() && first.peekLast().`val` <= second.peekLast().`val`)
                ) first else second
                val node = stack.removeLast()
                result.add(node.`val`)
                pushLeft(node.right, stack)
            }
            return result
        }
    }
}
