package com.shlapak.yaroslav.leetcode.problems.p0785

/**
 * LeetCode 785: Is Graph Bipartite?
 *
 * Determines whether the vertices can be divided into two sets with every edge crossing sets.
 *
 * @see <a href="https://leetcode.com/problems/is-graph-bipartite/">Problem statement</a>
 */
class IsGraphBipartite {
    /**
     * Colors each connected component by breadth-first traversal, checking every edge.
     * The input is not modified. V is the number of vertices and E the number of edges.
     *
     * Time: O(V + E).
     * Space: O(V).
     */
    class BreadthFirstSearch {
        fun isBipartite(graph: Array<IntArray>): Boolean {
            val colors = IntArray(graph.size)
            val queue = ArrayDeque<Int>()
            for (start in graph.indices) {
                if (colors[start] != 0) continue
                colors[start] = 1
                queue.addLast(start)
                while (queue.isNotEmpty()) {
                    val node = queue.removeFirst()
                    for (neighbor in graph[node]) {
                        if (colors[neighbor] == 0) {
                            colors[neighbor] = -colors[node]
                            queue.addLast(neighbor)
                        } else if (colors[neighbor] == colors[node]) {
                            return false
                        }
                    }
                }
            }
            return true
        }
    }

    /**
     * Uses two sets and a queue to put each neighbor in the opposite set.
     * Expected time: O(V + E); space: O(V), for V vertices and E edges.
     * The input is not modified.
     */
    class TwoSets {
        fun isBipartite(graph: Array<IntArray>): Boolean {
            val set1 = mutableSetOf<Int>()
            val set2 = mutableSetOf<Int>()
            val queue = ArrayDeque<Int>()

            for (start in graph.indices) {
                if (start in set1 || start in set2) continue
                set1.add(start)
                queue.addLast(start)
                while (queue.isNotEmpty()) {
                    val node = queue.removeFirst()
                    for (neighbor in graph[node]) {
                        val sameSet = if (node in set1) set1 else set2
                        val oppositeSet = if (node in set1) set2 else set1
                        if (neighbor in sameSet) return false
                        if (oppositeSet.add(neighbor)) queue.addLast(neighbor)
                    }
                }
            }
            return true
        }
    }

    /**
     * Colors each component with an explicit depth-first stack and checks every edge.
     * Time: O(V + E); space: O(V), for V vertices and E edges. The input is not modified.
     */
    class DepthFirstSearch {
        fun isBipartite(graph: Array<IntArray>): Boolean {
            val colors = IntArray(graph.size)
            val stack = ArrayDeque<Int>()
            for (start in graph.indices) {
                if (colors[start] != 0) continue
                colors[start] = 1
                stack.addLast(start)
                while (stack.isNotEmpty()) {
                    val node = stack.removeLast()
                    for (neighbor in graph[node]) {
                        if (colors[neighbor] == colors[node]) return false
                        if (colors[neighbor] == 0) {
                            colors[neighbor] = -colors[node]
                            stack.addLast(neighbor)
                        }
                    }
                }
            }
            return true
        }
    }

    /**
     * Unites all neighbors of each vertex, which must belong to the same set.
     * A vertex in the same union-find group as a neighbor signals a conflict.
     * Uses path compression and union by size; the input is not modified.
     *
     * Time: O((V + E) * α(V)); space: O(V), for V vertices and E edges.
     */
    class UnionFind {
        fun isBipartite(graph: Array<IntArray>): Boolean {
            val parent = IntArray(graph.size) { it }
            val size = IntArray(graph.size) { 1 }

            fun find(vertex: Int): Int {
                var root = vertex
                while (parent[root] != root) root = parent[root]
                var current = vertex
                while (parent[current] != current) {
                    val next = parent[current]
                    parent[current] = root
                    current = next
                }
                return root
            }

            fun union(a: Int, b: Int) {
                var rootA = find(a)
                var rootB = find(b)
                if (rootA == rootB) return
                if (size[rootA] < size[rootB]) {
                    val temp = rootA
                    rootA = rootB
                    rootB = temp
                }
                parent[rootB] = rootA
                size[rootA] += size[rootB]
            }

            for (node in graph.indices) {
                for (neighbor in graph[node]) {
                    if (find(node) == find(neighbor)) return false
                    union(graph[node][0], neighbor)
                }
            }
            return true
        }
    }
}
