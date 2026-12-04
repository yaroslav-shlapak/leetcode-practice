package com.shlapak.yaroslav.leetcode.problems.p0951

import com.shlapak.yaroslav.leetcode.common.TreeNode

/**
 * LeetCode 951: Flip Equivalent Binary Trees.
 *
 * Determines whether two trees can be made equal by swapping child subtrees.
 *
 * @see <a href="https://leetcode.com/problems/flip-equivalent-binary-trees/">Problem statement</a>
 */
class FlipEquivalentBinaryTrees {
    /**
     * Checks both possible child pairings recursively, including when values repeat.
     *
     * With the problem's unique values, time is O(n) and recursion space is O(h),
     * where n is the total number of nodes and h is the maximum tree height.
     * Repeated values can require more comparisons. Neither tree is modified.
     */
    class RecursivePairing {
        fun flipEquiv(root1: TreeNode?, root2: TreeNode?): Boolean {
            if (root1 == null || root2 == null) return root1 == null && root2 == null
            if (root1.`val` != root2.`val`) return false

            return (flipEquiv(root1.left, root2.left) && flipEquiv(root1.right, root2.right)) ||
                (flipEquiv(root1.left, root2.right) && flipEquiv(root1.right, root2.left))
        }
    }

    /**
     * Chooses a child pairing by comparing left-child values, then checks it with DFS.
     * Each tree must have unique node values, as guaranteed by the problem.
     *
     * Time: O(n), where n is the total number of nodes.
     * Space: O(h) for recursion, where h is the maximum tree height.
     * Neither tree is modified.
     */
    class UniqueValueDepthFirstSearch {
        fun flipEquiv(root1: TreeNode?, root2: TreeNode?): Boolean {
            var isEquivalent = true

            fun dfs(node1: TreeNode?, node2: TreeNode?) {
                if (!isEquivalent || (node1 == null && node2 == null)) return
                if (node1?.`val` != node2?.`val`) {
                    isEquivalent = false
                    return
                }

                if (node1?.left?.`val` == node2?.left?.`val`) {
                    dfs(node1?.left, node2?.left)
                    dfs(node1?.right, node2?.right)
                } else {
                    dfs(node1?.left, node2?.right)
                    dfs(node1?.right, node2?.left)
                }
            }

            dfs(root1, root2)
            return isEquivalent
        }
    }
}
