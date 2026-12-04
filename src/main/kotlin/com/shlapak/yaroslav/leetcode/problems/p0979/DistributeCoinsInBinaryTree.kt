package com.shlapak.yaroslav.leetcode.problems.p0979

import com.shlapak.yaroslav.leetcode.common.TreeNode
import kotlin.math.abs

/**
 * LeetCode 979: Distribute Coins in Binary Tree.
 *
 * Finds the minimum moves needed to give each node one coin.
 *
 * @see <a href="https://leetcode.com/problems/distribute-coins-in-binary-tree/">Problem statement</a>
 */
class DistributeCoinsInBinaryTree {
    /**
     * Computes each subtree's excess coins in postorder. The absolute excess must cross
     * the edge to its parent, so summing these transfers gives the minimum moves.
     * The tree is not modified, and its total coin count must equal its node count.
     *
     * Time: O(n), where n is the number of nodes.
     * Space: O(h) for recursion, where h is the tree height.
     */
    class DepthFirstSearch {
        fun distributeCoins(root: TreeNode?): Int {
            var moves = 0

            fun excess(node: TreeNode?): Int {
                if (node == null) return 0
                val left = excess(node.left)
                val right = excess(node.right)
                moves += abs(left) + abs(right)
                return node.`val` + left + right - 1
            }

            excess(root)
            return moves
        }
    }
}
