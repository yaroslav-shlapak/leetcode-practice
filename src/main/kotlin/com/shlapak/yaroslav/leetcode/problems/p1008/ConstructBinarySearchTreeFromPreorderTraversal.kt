package com.shlapak.yaroslav.leetcode.problems.p1008

import com.shlapak.yaroslav.leetcode.common.TreeNode

/**
 * LeetCode 1008: Construct Binary Search Tree from Preorder Traversal.
 *
 * Reconstructs a binary search tree from its preorder traversal.
 *
 * @see <a href="https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/">Problem statement</a>
 */
class ConstructBinarySearchTreeFromPreorderTraversal {
    /**
     * Builds each subtree until the next value exceeds its ancestor's upper bound.
     * Assumes the input is a valid BST preorder with distinct values; it is not modified.
     *
     * Time: O(n). Space: O(h) recursion, excluding the result, where h is tree height.
     */
    class Bounds {
        fun bstFromPreorder(preorder: IntArray): TreeNode? {
            var index = 0

            fun build(upper: Long): TreeNode? {
                if (index == preorder.size || preorder[index].toLong() >= upper) return null
                val node = TreeNode(preorder[index++])
                node.left = build(node.`val`.toLong())
                node.right = build(upper)
                return node
            }

            return build(Long.MAX_VALUE)
        }
    }
}
