package com.shlapak.yaroslav.leetcode.problems.p1146

/**
 * LeetCode 1146: Snapshot Array.
 *
 * Stores updates to a zero-initialized array and reads values from saved versions.
 *
 * @see <a href="https://leetcode.com/problems/snapshot-array/">Problem statement</a>
 */
class SnapshotArray {
    /**
     * Updates a working array in place. Each `snap()` saves a full copy, and `get()`
     * reads the requested index directly from that copy.
     *
     * Time: O(n) to initialize, O(1) for set and get, and amortized O(n) for snap.
     * Space: O(n * (s + 1)), where n is the length and s is the snapshot count.
     */
    class FullArrayCopy(length: Int) {
        private val current: IntArray = IntArray(length)
        private val snapshots: MutableList<IntArray> = mutableListOf()

        fun set(index: Int, `val`: Int): Unit {
            current[index] = `val`
        }

        fun snap(): Int {
            snapshots.add(current.copyOf())
            return snapshots.lastIndex
        }

        fun get(index: Int, snap_id: Int): Int = snapshots[snap_id][index]
    }

    /**
     * Stores updates in a hash map keyed by (index, snapshot ID). `get()` scans IDs
     * backward from the requested snapshot and returns the first value found, or zero
     * if the index has no update at or before that snapshot. Indices must be valid.
     *
     * Time: O(1) to initialize and to snap, expected amortized O(1) for set, and up to
     * O(s) expected time for get, where s is the snapshot count.
     * Space: O(u + 1), where u is the number of distinct updated (index, snapshot ID) pairs.
     */
    class HashMapLinearSearch(@Suppress("UNUSED_PARAMETER") length: Int) {
        private val changes: MutableMap<Pair<Int, Int>, Int> = HashMap()
        private var nextSnapId: Int = 0

        fun set(index: Int, `val`: Int): Unit {
            changes[Pair(index, nextSnapId)] = `val`
        }

        fun snap(): Int = nextSnapId++

        fun get(index: Int, snap_id: Int): Int {
            for (id in snap_id downTo 0) {
                val value: Int? = changes[Pair(index, id)]
                if (value != null) return value
            }
            return 0
        }
    }

    /**
     * Each `set()` copies the path from the root to the updated leaf and shares the untouched
     * subtrees. `snap()` saves the current root, and `get()` follows that root to the index.
     * A null subtree represents an interval of zeros.
     *
     * Time: O(1) to initialize, O(log(n + 1)) for set and get, and amortized O(1) for snap.
     * Space: O(1 + s + u * log(n + 1)), where n is the length, s is the snapshot count,
     * and u is the number of set calls. Each update uses O(log(n + 1)) stack space.
     */
    class PersistentSegmentTree(private val length: Int) {
        private class Node(
            val left: Node? = null,
            val right: Node? = null,
            val value: Int = 0,
        )

        private var root: Node? = null
        private val snapshots: MutableList<Node?> = mutableListOf()

        fun set(index: Int, `val`: Int): Unit {
            root = update(root, 0, length - 1, index, `val`)
        }

        fun snap(): Int {
            snapshots.add(root)
            return snapshots.lastIndex
        }

        fun get(index: Int, snap_id: Int): Int = read(snapshots[snap_id], 0, length - 1, index)

        private fun update(node: Node?, low: Int, high: Int, index: Int, value: Int): Node {
            if (low == high) return Node(value = value)

            val mid: Int = low + (high - low) / 2
            return if (index <= mid) {
                Node(left = update(node?.left, low, mid, index, value), right = node?.right)
            } else {
                Node(left = node?.left, right = update(node?.right, mid + 1, high, index, value))
            }
        }

        private fun read(node: Node?, low: Int, high: Int, index: Int): Int {
            if (node == null) return 0
            if (low == high) return node.value

            val mid: Int = low + (high - low) / 2
            return if (index <= mid) {
                read(node.left, low, mid, index)
            } else {
                read(node.right, mid + 1, high, index)
            }
        }
    }

    /**
     * Keeps an ordered list of (snapshot ID, value) pairs per index. `set()` replaces the last
     * entry if it belongs to the current snapshot ID and appends otherwise. `snap()` advances
     * the ID, and `get()` uses binary search to find the last entry at or before the requested ID.
     *
     * Time: O(n) to initialize, amortized O(1) for set, O(1) for snap, and O(log(k + 1))
     * for get, where k is the queried index's history size including its initial entry.
     * Space: O(n + u), where n is the length and u is the total number of appended entries.
     */
    class VersionedHistoryBinarySearch(length: Int) {
        private val history: Array<MutableList<Pair<Int, Int>>> = Array(length) {
            mutableListOf(Pair(0, 0))
        }
        private var nextSnapId: Int = 0

        fun set(index: Int, `val`: Int): Unit {
            val changes: MutableList<Pair<Int, Int>> = history[index]
            val change: Pair<Int, Int> = Pair(nextSnapId, `val`)
            if (changes.last().first == nextSnapId) {
                changes[changes.lastIndex] = change
            } else {
                changes.add(change)
            }
        }

        fun snap(): Int = nextSnapId++

        fun get(index: Int, snap_id: Int): Int {
            val changes: MutableList<Pair<Int, Int>> = history[index]
            var left: Int = 0
            var right: Int = changes.size

            // Find the first change after the requested snapshot. Entry zero always qualifies.
            while (left < right) {
                val mid: Int = left + (right - left) / 2
                if (changes[mid].first <= snap_id) {
                    left = mid + 1
                } else {
                    right = mid
                }
            }

            return changes[left - 1].second
        }
    }
}
