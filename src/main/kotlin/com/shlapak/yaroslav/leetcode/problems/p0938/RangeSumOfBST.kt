package com.shlapak.yaroslav.leetcode.problems.p0938

import com.shlapak.yaroslav.leetcode.common.TreeNode
import java.util.ArrayDeque

/**
 * LeetCode 938: Range Sum of BST.
 *
 * Sums the values in a binary search tree within an inclusive range.
 *
 * @see <a href="https://leetcode.com/problems/range-sum-of-bst/">Problem statement</a>
 */
class RangeSumOfBST {
    /**
     * Traverses the tree with a stack, skipping subtrees outside the range using BST ordering.
     * Values are unique, and the tree is not modified.
     *
     * Time: O(n) in the worst case, where n is the number of nodes.
     * Space: O(h), where h is the tree height.
     */
    class DepthFirstSearch {
        fun rangeSumBST(root: TreeNode?, low: Int, high: Int): Int {
            if (root == null) return 0
            val stack = ArrayDeque<TreeNode>()
            stack.addLast(root)
            var sum = 0
            while (stack.isNotEmpty()) {
                val node = stack.removeLast()
                val value = node.`val`
                if (value in low..high) sum += value
                if (value > low) node.left?.let(stack::addLast)
                if (value < high) node.right?.let(stack::addLast)
            }
            return sum
        }
    }
}
